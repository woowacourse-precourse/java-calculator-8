package calculator;

import camp.nextstep.edu.missionutils.Console;

public class InputReader {

	public String read() {
		String input = Console.readLine();
		Console.close();
		return input;
	}
}
