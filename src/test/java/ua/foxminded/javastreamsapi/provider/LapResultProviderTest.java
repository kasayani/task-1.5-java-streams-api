package ua.foxminded.javastreamsapi.provider;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.javastreamsapi.domain.LapResult;
import ua.foxminded.javastreamsapi.domain.Racer;
import ua.foxminded.javastreamsapi.provider.impl.LapResultProviderImpl;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LapResultProviderTest {

    @Mock
    private LapResultValidator validator;

    @InjectMocks
    private LapResultProviderImpl provider;


    @Test
    void shouldReturnSortedLapResults() {
        Racer ricciardo = racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER");
        Racer vettel = racer("SVF", "Sebastian Vettel", "FERRARI");

        Map<String, Racer> racers = Map.of(
                "DRR", ricciardo,
                "SVF", vettel
        );

        Map<String, LocalDateTime> startTimes = new LinkedHashMap<>();
        startTimes.put("SVF", LocalDateTime.of(2018, 5, 24, 12,
                2, 58, 917_000_000));
        startTimes.put("DRR", LocalDateTime.of(2018, 5, 24, 12,
                14, 12, 54_000_000));

        Map<String, LocalDateTime> endTimes = new LinkedHashMap<>();
        endTimes.put("SVF", LocalDateTime.of(2018, 5, 24, 12,
                4, 11, 332_000_000));
        endTimes.put("DRR", LocalDateTime.of(2018, 5, 24, 12,
                15, 24, 67_000_000));

        List<LapResult> results = provider.provideLapResults(racers, startTimes, endTimes);

        assertAll(
                () -> assertThat(results).hasSize(2),
                () -> assertThat(results.get(0).getRacer()).isEqualTo(ricciardo),
                () -> assertThat(results.get(1).getRacer()).isEqualTo(vettel));
    }

    @Test
    void shouldThrowExceptionWhenValidatorFails() {
        Racer ricciardo = racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER");

        Map<String, Racer> racers = Map.of("DRR", ricciardo);

        LocalDateTime start = LocalDateTime.of(2018, 5, 24, 12,
                14, 12, 54_000_000);
        LocalDateTime end = LocalDateTime.of(2018, 5, 24, 12,
                15, 24, 67_000_000);

        Map<String, LocalDateTime> startTimes = Map.of("DRR", start);
        Map<String, LocalDateTime> endTimes = Map.of("DRR", end);

        doThrow(new IllegalStateException("Invalid race data"))
                .when(validator).validate("DRR", ricciardo, start, end);

        assertThatThrownBy(() -> provider.provideLapResults(racers, startTimes, endTimes))
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Invalid race data");
    }

    private Racer racer(String abbreviation, String name, String team) {
        return Racer.builder()
                .abbreviation(abbreviation)
                .racerName(name)
                .teamName(team)
                .build();
    }
}
