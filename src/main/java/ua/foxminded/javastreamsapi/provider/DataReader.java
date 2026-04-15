package ua.foxminded.javastreamsapi.provider;

import java.io.IOException;
import java.util.List;

public interface DataReader {

    List<String> readLines(String resourcePath) throws IOException;
}
