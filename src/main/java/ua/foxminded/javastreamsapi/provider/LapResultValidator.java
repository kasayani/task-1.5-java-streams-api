package ua.foxminded.javastreamsapi.provider;

import ua.foxminded.javastreamsapi.domain.Racer;

import java.time.LocalDateTime;

public interface LapResultValidator {
    void validate(String abbreviation, Racer racer, LocalDateTime startTime, LocalDateTime endTime)
            throws IllegalStateException;
}
