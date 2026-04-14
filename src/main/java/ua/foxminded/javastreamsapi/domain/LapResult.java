package ua.foxminded.javastreamsapi.domain;

import java.time.Duration;
import java.util.Objects;

public class LapResult {

    private final Racer racer;
    private final Duration lapTime;

    public LapResult(Racer racer, Duration lapTime) {
        this.racer = racer;
        this.lapTime = lapTime;
    }

    public Duration getLapTime() {
        return lapTime;
    }

    public Racer getRacer() {
        return racer;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof LapResult lapResult)) {
            return false;
        }
        return Objects.equals(racer, lapResult.racer) && Objects.equals(lapTime, lapResult.lapTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(racer, lapTime);
    }

    @Override
    public String toString() {
        return "LapResult{" +
                "racer=" + racer +
                ", lapTime=" + lapTime +
                '}';
    }
}
