package ua.foxminded.javastreamsapi.app;

import ua.foxminded.javastreamsapi.provider.LapResultProvider;
import ua.foxminded.javastreamsapi.provider.LapResultViewProvider;
import ua.foxminded.javastreamsapi.provider.impl.LapResultProviderImpl;
import ua.foxminded.javastreamsapi.provider.impl.LapResultValidatorImpl;
import ua.foxminded.javastreamsapi.provider.impl.LapResultViewProviderImpl;
import ua.foxminded.javastreamsapi.service.RaceResultService;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        String abbreviationsPath = "data/abbreviations.txt";
        String startLogPath = "data/start.log";
        String endLogPath = "data/end.log";

        DataReader dataReader = new DataReader();
        DataParser dataParser = new DataParser();
        LapResultProvider lapResultProvider = new LapResultProviderImpl(new LapResultValidatorImpl());
        LapResultViewProvider lapResultViewProvider = new LapResultViewProviderImpl();

        RaceResultService raceResultService = new RaceResultService(dataReader,
                dataParser, lapResultProvider, lapResultViewProvider);

        try {
            String output = raceResultService.generateReport(abbreviationsPath, startLogPath, endLogPath);
            System.out.println(output);
        } catch (IllegalStateException e) {
            System.out.println("Invalid race data: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Failed to read input data: " + e.getMessage());
        }
    }
}
