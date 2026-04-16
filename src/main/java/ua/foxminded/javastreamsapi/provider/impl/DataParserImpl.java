package ua.foxminded.javastreamsapi.provider.impl;

import ua.foxminded.javastreamsapi.domain.Racer;
import ua.foxminded.javastreamsapi.provider.DataParser;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataParserImpl implements DataParser {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH:mm:ss.SSS");

    @Override
    public Map<String, Racer> parseRacers(List<String> lines) {
        return lines.stream()
                .map(line -> line.split("_"))
                .collect(Collectors.toMap(
                        parts -> parts[0],
                        parts -> Racer.builder()
                                .abbreviation(parts[0])
                                .racerName(parts[1])
                                .teamName(parts[2])
                                .build())
                );
    }

    @Override
    public Map<String, LocalDateTime> parseLogTimes(List<String> lines) {
        return lines.stream()
                .map(line -> new String[]{
                        line.substring(0, 3),
                        line.substring(3)
                })
                .collect(Collectors.toMap(
                        parts -> parts[0],
                        parts -> LocalDateTime.parse(parts[1], FORMATTER))
                );
    }
}
