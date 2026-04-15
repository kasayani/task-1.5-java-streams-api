package ua.foxminded.javastreamsapi.service;

import ua.foxminded.javastreamsapi.provider.DataParser;
import ua.foxminded.javastreamsapi.provider.DataReader;
import ua.foxminded.javastreamsapi.domain.LapResult;
import ua.foxminded.javastreamsapi.domain.Racer;
import ua.foxminded.javastreamsapi.provider.LapResultProvider;
import ua.foxminded.javastreamsapi.provider.LapResultViewProvider;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class RaceResultService {

    private final DataReader dataReader;
    private final DataParser dataParser;
    private final LapResultProvider lapResultProvider;
    private final LapResultViewProvider lapResultViewProvider;

    public RaceResultService(DataReader dataReader, DataParser dataParser,
                             LapResultProvider lapResultProvider, LapResultViewProvider lapResultViewProvider) {
        this.dataReader = dataReader;
        this.dataParser = dataParser;
        this.lapResultProvider = lapResultProvider;
        this.lapResultViewProvider = lapResultViewProvider;
    }

    public String generateReport(String abbreviationsPath, String startLogPath, String endLogPath) throws IOException {
        List<String> abbreviations = dataReader.readLines(abbreviationsPath);
        List<String> startLog = dataReader.readLines(startLogPath);
        List<String> endLog = dataReader.readLines(endLogPath);

        Map<String, Racer> racers = dataParser.parseRacers(abbreviations);
        Map<String, LocalDateTime> startTimes = dataParser.parseLogTimes(startLog);
        Map<String, LocalDateTime> endTimes = dataParser.parseLogTimes(endLog);

        List<LapResult> lapResults = lapResultProvider.provideLapResults(racers, startTimes, endTimes);

        return lapResultViewProvider.provideView(lapResults);
    }
}
