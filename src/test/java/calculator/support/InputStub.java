package calculator.support;
import calculator.port.InputPort;
import java.util.*;

public final class InputStub implements InputPort {
    private final Deque<String> q = new ArrayDeque<>();

    public InputStub(String... lines) {
        Collections.addAll(q, lines);
    }

    @Override public String readLine() {
        return q.removeFirst();
    }
}