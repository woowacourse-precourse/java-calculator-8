// src/test/java/calculator/support/OutputSpy.java
package calculator.support;

import calculator.port.OutputPort;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class OutputSpy implements OutputPort {
    private final List<String> lines = new ArrayList<>();
    @Override public void writeLine(String text) {
        lines.add(text);
    }

    public List<String> lines() {
        return Collections.unmodifiableList(lines);
    }

    public String lastLine() {
        return lines.get(lines.size() - 1);
    }

    public long count(String text) {
        return lines.stream().filter(text::equals).count();
    }
}