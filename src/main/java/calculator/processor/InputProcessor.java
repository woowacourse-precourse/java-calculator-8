package calculator.processor;

import calculator.validation.NumberValidator;
import calculator.view.InputView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class InputProcessor {

    private final String input;
    private final DelimiterProcessor delimiterProcessor;

    public InputProcessor() {
        this.input = normalize(InputView.getInput());
        this.delimiterProcessor = new DelimiterProcessor();
    }

    public List<Integer> process() {
        if (input == null || input.isEmpty()) {
            return Collections.emptyList();
        }

        String[] numbers;

        if (input.startsWith("//")) {
            // 커스텀 검증
            NumberValidator.validateCustomInput(input);

            numbers = delimiterProcessor.customDelimiterProcess(input);
        }
        else {
            numbers = delimiterProcessor.basicDelimiterProcess(input);
        }

        for (String num : numbers) {
            NumberValidator.validateNumberToken(num);
        }

        return parseToIntegers(numbers);
    }

    private List<Integer> parseToIntegers(String[] num) {
        List<Integer> result = new ArrayList<>();

        if (num == null) return result;

        for (String n : num) {
            result.add(Integer.parseInt(n));
        }

        return result;
    }

    private static String normalize(String s) {
        if (s == null) return null;

        s = s.replace("\r\n", "\n").replace("\r", "\n");
        s = s.replace("\\n", "\n");

        return s;
    }
}
