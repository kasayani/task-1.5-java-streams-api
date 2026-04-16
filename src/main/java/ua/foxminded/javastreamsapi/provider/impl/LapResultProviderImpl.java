package ua.foxminded.javastreamsapi.provider.impl;

import ua.foxminded.javastreamsapi.provider.LapResultValidator;
import ua.foxminded.javastreamsapi.domain.LapResult;
import ua.foxminded.javastreamsapi.domain.Racer;
import ua.foxminded.javastreamsapi.provider.LapResultProvider;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class LapResultProviderImpl implements LapResultProvider {

    private final LapResultValidator validator;

    public LapResultProviderImpl(LapResultValidator validator) {
        this.validator = validator;
    }

    @Override
    public List<LapResult> provideLapResults(Map<String, Racer> racers,
                                               Map<String, LocalDateTime> startTimes, Map<String, LocalDateTime> endTimes) {
        List<LapResult> lapResults = new ArrayList<>();
        for (Map.Entry<String, LocalDateTime> startEntry : startTimes.entrySet()) {
            LocalDateTime timeStart = startEntry.getValue();
            String racerAbbreviation = startEntry.getKey();
            LocalDateTime timeEnd = endTimes.get(racerAbbreviation);
            Racer racer = racers.get(racerAbbreviation);

            validator.validate(racerAbbreviation, racer, timeStart, timeEnd);

            Duration lapTime = Duration.between(timeStart, timeEnd);

            LapResult lapResult = new LapResult(racer, lapTime);
            lapResults.add(lapResult);
        }
        return sortLapResultsByTime(lapResults);
    }

    private List<LapResult> sortLapResultsByTime(List<LapResult> lapResults) {
        return lapResults.stream()
                .sorted(Comparator.comparing(LapResult::getLapTime))
                .collect(Collectors.toList());
    }
}
