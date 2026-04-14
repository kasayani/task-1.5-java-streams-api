package ua.foxminded.javastreamsapi.app;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DataReaderTest {

    private DataReader dataReader;

    @BeforeEach
    void setup() {
        dataReader = new DataReader();
    }

    @Test
    void shouldReadLinesFromResourceFile() throws IOException {
        List<String> actual = dataReader.readLines("data/test-log.txt");

        assertThat(actual).containsExactly("line1", "line2", "line3");
    }

    @Test
    void shouldThrowExceptionWhenResourceNotFound() {
        assertThatThrownBy(() -> dataReader.readLines("data/missing-file.txt"))
                .isInstanceOf(IOException.class)
                .hasMessage("Resource not found: data/missing-file.txt");
    }
}
