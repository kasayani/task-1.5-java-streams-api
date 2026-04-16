package ua.foxminded.javastreamsapi.provider.impl;

import ua.foxminded.javastreamsapi.provider.LapResultValidator;
import ua.foxminded.javastreamsapi.domain.Racer;

import java.time.LocalDateTime;

public class LapResultValidatorImpl implements LapResultValidator {

    @Override
    public void validate(String abbreviation, Racer racer, LocalDateTime startTime, LocalDateTime endTime) {
        if (racer == null) {
            throw new IllegalStateException("Racer not found for abbreviation: " + abbreviation);
        }
        if (startTime == null) {
            throw new IllegalStateException("Start time not found for abbreviation: " + abbreviation);
        }
        if (endTime == null) {
            throw new IllegalStateException("End time not found for abbreviation: " + abbreviation);
        }
        if (endTime.isBefore(startTime)) {
            throw new IllegalStateException("End time is before start time for abbreviation: " + abbreviation);
        }
    }
}
