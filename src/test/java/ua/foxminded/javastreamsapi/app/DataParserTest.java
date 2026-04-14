package ua.foxminded.javastreamsapi.app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.foxminded.javastreamsapi.domain.Racer;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

class DataParserTest {

    private DataParser parser;

    @BeforeEach
    void setUp() {
        parser = new DataParser();
    }

    @Test
    void shouldParseRacers() {
        List<String> lines = List.of(
                "DRR_Daniel Ricciardo_RED BULL RACING TAG HEUER",
                "SVF_Sebastian Vettel_FERRARI"
        );

        Map<String, Racer> actual = parser.parseRacers(lines);

        assertThat(actual).hasSize(2);
        assertThat(actual.get("DRR").getAbbreviation()).isEqualTo("DRR");
        assertThat(actual.get("DRR").getRacerName()).isEqualTo("Daniel Ricciardo");
        assertThat(actual.get("DRR").getTeamName()).isEqualTo("RED BULL RACING TAG HEUER");

        assertThat(actual.get("SVF").getAbbreviation()).isEqualTo("SVF");
        assertThat(actual.get("SVF").getRacerName()).isEqualTo("Sebastian Vettel");
        assertThat(actual.get("SVF").getTeamName()).isEqualTo("FERRARI");
    }

    @Test
    void shouldParseLogTimes() {
        List<String> lines = List.of(
                "SVF2018-05-24_12:02:58.917",
                "DRR2018-05-24_12:14:12.054"
        );
        Map<String, LocalDateTime> actual = parser.parseLogTimes(lines);

        assertThat(actual)
                .hasSize(2)
                .containsEntry("SVF", LocalDateTime.of(2018, 5, 24, 12,
                        2, 58, 917_000_000))
                .containsEntry("DRR", LocalDateTime.of(2018, 5, 24, 12,
                        14, 12, 54_000_000));
    }
}
