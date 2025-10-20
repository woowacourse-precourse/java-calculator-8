package calculator;

import java.util.List;

public class ParsedResult {

	private final List<Integer> numbers;

	public ParsedResult(List<Integer> numbers) {
		this.numbers = numbers;
	}

	public int getSum() {
		return numbers.stream()
			.reduce(0, Integer::sum);
	}
}
