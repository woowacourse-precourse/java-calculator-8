package calculator.io;

import calculator.port.InputPort;
import calculator.port.OutputPort;
import camp.nextstep.edu.missionutils.Console;

public final class MissionUtilsConsoleAdapter implements InputPort, OutputPort {
    @Override public String readLine() { return Console.readLine(); }
    @Override public void writeLine(String text) { System.out.println(text); }
}