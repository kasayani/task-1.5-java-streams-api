package ua.foxminded.javastreamsapi.provider;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.foxminded.javastreamsapi.domain.LapResult;
import ua.foxminded.javastreamsapi.domain.Racer;
import ua.foxminded.javastreamsapi.provider.impl.LapResultViewProviderImpl;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class LapResultViewProviderTest {

    private static final String LINE_SEPARATOR = System.lineSeparator();
    private static final String SEPARATOR =
            "------------------------------------------------------------------------";

    private LapResultViewProvider viewProvider;

    @BeforeEach
    void setUp() {
        viewProvider = new LapResultViewProviderImpl(15);
    }

    @Test
    void shouldFormatSingleLapResultCorrectly() {
        List<LapResult> lapResults = List.of(
                lapResult("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER", 72_013)
        );

        String actual = viewProvider.provideView(lapResults);

        String expected = String.format(
                "%-4s%-22s | %-32s | %s",
                "1.",
                "Daniel Ricciardo",
                "RED BULL RACING TAG HEUER",
                "1:12.013"
        ) + LINE_SEPARATOR;

        assertThat(actual).isEqualTo(expected);
    }

    @Test
    void shouldNotAddSeparatorWhenLapResultsSizeIsFifteenOrLess() {
        List<LapResult> lapResults = new ArrayList<>();

        for (int i = 1; i <= 15; i++) {
            lapResults.add(lapResult(
                    "R" + i,
                    "Racer " + i,
                    "Team " + i,
                    72_000 + i
            ));
        }

        String actual = viewProvider.provideView(lapResults);

        assertThat(actual).doesNotContain(SEPARATOR);
    }

    @Test
    void shouldAddSeparatorBeforeSixteenthResult() {
        List<LapResult> lapResults = new ArrayList<>();

        for (int i = 1; i <= 16; i++) {
            lapResults.add(lapResult(
                    "R" + i,
                    "Racer " + i,
                    "Team " + i,
                    72_000 + i
            ));
        }

        String actual = viewProvider.provideView(lapResults);

        String expectedSeparatorPosition = SEPARATOR + LINE_SEPARATOR
                + String.format(
                "%-4s%-22s | %-32s | %s",
                "16.",
                "Racer 16",
                "Team 16",
                "1:12.016"
        );

        assertThat(actual).contains(expectedSeparatorPosition);
    }

    private LapResult lapResult(String abbreviation, String racerName, String teamName, long millis) {
        Racer racer = Racer.builder()
                .abbreviation(abbreviation)
                .racerName(racerName)
                .teamName(teamName)
                .build();

        return new LapResult(racer, Duration.ofMillis(millis));
    }
}
