package ua.foxminded.javastreamsapi.provider.impl;

import ua.foxminded.javastreamsapi.domain.LapResult;
import ua.foxminded.javastreamsapi.provider.LapResultViewProvider;

import java.time.Duration;
import java.util.List;

public class LapResultViewProviderImpl implements LapResultViewProvider {

    private static final String SEPARATOR =
            "------------------------------------------------------------------------";
    private final int topRacers;

    public LapResultViewProviderImpl(int topRacers) {
        this.topRacers = topRacers;
    }

    @Override
    public String provideView(List<LapResult> lapResults) {
        StringBuilder top15Racers = new StringBuilder();
        StringBuilder restRacers = new StringBuilder();

        for (int i = 0; i < lapResults.size(); i++) {
            int placeNumber = i + 1;
            LapResult lapResult = lapResults.get(i);
            String racerName = lapResult.getRacer().getRacerName();
            String teamName = lapResult.getRacer().getTeamName();
            String laptime = formatLapTime(lapResult.getLapTime());

            StringBuilder target = placeNumber <= topRacers ? top15Racers : restRacers;
            String row = String.format(
                    "%-4s%-22s | %-32s | %s",
                    placeNumber + ".",
                    racerName,
                    teamName,
                    laptime
            );
            target.append(row).append(System.lineSeparator());
        }
        if (!restRacers.isEmpty()) {
            restRacers.insert(0, SEPARATOR + System.lineSeparator());
        }
        return top15Racers.append(restRacers).toString();
    }

    private String formatLapTime(Duration lapTime) {
        return String.format("%d:%02d.%03d",
                lapTime.toMinutesPart(),
                lapTime.toSecondsPart(),
                lapTime.toMillisPart());
    }
}
