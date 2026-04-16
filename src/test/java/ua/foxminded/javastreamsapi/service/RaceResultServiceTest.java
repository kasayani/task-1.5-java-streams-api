package ua.foxminded.javastreamsapi.service;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ua.foxminded.javastreamsapi.provider.DataParser;
import ua.foxminded.javastreamsapi.provider.DataReader;
import ua.foxminded.javastreamsapi.domain.LapResult;
import ua.foxminded.javastreamsapi.domain.Racer;
import ua.foxminded.javastreamsapi.provider.LapResultProvider;
import ua.foxminded.javastreamsapi.provider.LapResultViewProvider;

import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RaceResultServiceTest {

    @Mock
    private DataReader dataReader;

    @Mock
    private DataParser dataParser;

    @Mock
    private LapResultProvider lapResultProvider;

    @Mock
    private LapResultViewProvider lapResultViewProvider;

    @InjectMocks
    RaceResultService raceResultService;

    @Test
    void shouldReturnGeneratedStringReport() throws IOException {
        String abbreviationsPath = "data/abbreviations.txt";
        String startLogPath = "data/start.log";
        String endLogPath = "data/end.log";

        List<String> abbreviationLines = List.of("DRR_Daniel Ricciardo_RED BULL RACING TAG HEUER");
        List<String> startLogLines = List.of("DRR2018-05-24_12:14:12.054");
        List<String> endLogLines = List.of("DRR2018-05-24_12:15:24.067");

        Racer racer = Racer.builder()
                .abbreviation("DRR")
                .racerName("Daniel Ricciardo")
                .teamName("RED BULL RACING TAG HEUER")
                .build();

        Map<String, Racer> racers = Map.of("DRR", racer);
        Map<String, LocalDateTime> startTimes = Map.of(
                "DRR", LocalDateTime.of(2018, 5, 24, 12,
                        14, 12, 54_000_000)
        );
        Map<String, LocalDateTime> endTimes = Map.of(
                "DRR", LocalDateTime.of(2018, 5, 24, 12,
                        15, 24, 67_000_000)
        );

        List<LapResult> lapResults = List.of(
                new LapResult(racer, Duration.ofMillis(72_013))
        );

        when(dataReader.readLines(abbreviationsPath)).thenReturn(abbreviationLines);
        when(dataReader.readLines(startLogPath)).thenReturn(startLogLines);
        when(dataReader.readLines(endLogPath)).thenReturn(endLogLines);

        when(dataParser.parseRacers(abbreviationLines)).thenReturn(racers);
        when(dataParser.parseLogTimes(startLogLines)).thenReturn(startTimes);
        when(dataParser.parseLogTimes(endLogLines)).thenReturn(endTimes);

        when(lapResultProvider.provideLapResults(racers, startTimes, endTimes)).thenReturn(lapResults);
        when(lapResultViewProvider.provideView(lapResults)).thenReturn("formatted report");

        String actual = raceResultService.generateReport(abbreviationsPath, startLogPath, endLogPath);

        assertThat(actual).isEqualTo("formatted report");

        verify(dataReader).readLines(abbreviationsPath);
        verify(dataReader).readLines(startLogPath);
        verify(dataReader).readLines(endLogPath);

        verify(dataParser).parseRacers(abbreviationLines);
        verify(dataParser).parseLogTimes(startLogLines);
        verify(dataParser).parseLogTimes(endLogLines);

        verify(lapResultProvider).provideLapResults(racers, startTimes, endTimes);
        verify(lapResultViewProvider).provideView(lapResults);
    }
}
