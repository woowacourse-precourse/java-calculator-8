// src/test/java/calculator/support/InputStub.java
package calculator.support;

import calculator.port.InputPort;

public final class InputStub implements InputPort {
    private final String line;
    public InputStub(String line) {
        this.line = line;
    }
    @Override public String readLine() {
        return line;
    }
}