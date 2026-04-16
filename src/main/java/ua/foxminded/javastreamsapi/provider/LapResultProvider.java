package ua.foxminded.javastreamsapi.provider;

import ua.foxminded.javastreamsapi.domain.LapResult;
import ua.foxminded.javastreamsapi.domain.Racer;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface LapResultProvider {

    List<LapResult> provideLapResults(Map<String, Racer> racers,
                                        Map<String, LocalDateTime> startTimes, Map<String, LocalDateTime> endTimes);
}
