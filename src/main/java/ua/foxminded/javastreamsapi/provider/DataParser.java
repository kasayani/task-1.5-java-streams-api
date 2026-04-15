package ua.foxminded.javastreamsapi.provider;

import ua.foxminded.javastreamsapi.domain.Racer;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public interface DataParser {

    Map<String, Racer> parseRacers(List<String> lines);

    Map<String, LocalDateTime> parseLogTimes(List<String> lines);
}
