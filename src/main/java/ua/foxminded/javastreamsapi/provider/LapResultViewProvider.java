package ua.foxminded.javastreamsapi.provider;

import ua.foxminded.javastreamsapi.domain.LapResult;

import java.util.List;

public interface LapResultViewProvider {

    String provideView(List<LapResult> lapResults);
}
