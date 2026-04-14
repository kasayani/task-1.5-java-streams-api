package ua.foxminded.javastreamsapi.provider;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.foxminded.javastreamsapi.domain.Racer;
import ua.foxminded.javastreamsapi.provider.impl.LapResultValidatorImpl;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class LapResultValidatorTest {

    private LapResultValidator validator;

    @BeforeEach
    void setUp() {
        validator = new LapResultValidatorImpl();
    }

    @Test
    void shouldNotThrowExceptionWhenDataIsValid() {
        Racer racer = racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER");
        LocalDateTime start = time(12, 14, 12, 54);
        LocalDateTime end = time(12, 15, 24, 67);

        assertThatCode(() -> validator.validate("DRR", racer, start, end))
                .doesNotThrowAnyException();
    }

    @Test
    void shouldThrowExceptionWhenRacerIsNull() {
        LocalDateTime start = time(12, 14, 12, 54);
        LocalDateTime end = time(12, 15, 24, 67);

        assertThatThrownBy(() -> validator.validate("DRR", null, start, end))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void shouldThrowExceptionWhenStartTimeIsNull() {
        Racer racer = racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER");
        LocalDateTime end = time(12, 15, 24, 67);

        assertThatThrownBy(() -> validator.validate("DRR", racer, null, end))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void shouldThrowExceptionWhenEndTimeIsNull() {
        Racer racer = racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER");
        LocalDateTime start = time(12, 15, 24, 67);

        assertThatThrownBy(() -> validator.validate("DRR", racer, start, null))
                .isInstanceOf(IllegalStateException.class);
    }

    @Test
    void shouldThrowExceptionWhenEndTimeIsBeforeStartTime() {
        Racer racer = racer("DRR", "Daniel Ricciardo", "RED BULL RACING TAG HEUER");
        LocalDateTime start = time(12, 15, 24, 67);
        LocalDateTime end = time(12, 14, 12, 54);

        assertThatThrownBy(() -> validator.validate("DRR", racer, start, end))
                .isInstanceOf(IllegalStateException.class);
    }

    private Racer racer(String abbr, String name, String team) {
        return Racer.builder()
                .abbreviation(abbr)
                .racerName(name)
                .teamName(team)
                .build();
    }

    private LocalDateTime time(int h, int m, int s, int millis) {
        return LocalDateTime.of(2018, 5, 24, h, m, s, millis * 1_000_000);
    }
}
