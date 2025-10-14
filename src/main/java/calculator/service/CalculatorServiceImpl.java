package calculator.service;

import calculator.domain.enums.Delimiter;
import calculator.view.OutputView;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class CalculatorServiceImpl implements CalculatorService{

    private final OutputView outputView;

    public CalculatorServiceImpl(OutputView outputView){
        this.outputView = outputView;
    }

    @Override
    public void calculate(String input) {
        List<String> delimiters = Delimiter.getAllDelimiters();
        input = parseCustomDelimiter(input,delimiters);

        // 구분자 리스트를 통해 정규 표현식을 만듭니다.
        String regex = delimiters.stream()
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));

        int answer = Arrays.stream(input.split(regex))
                .mapToInt(Integer::parseInt)
                .sum();

        outputView.printAnswer(answer);
    }

    private String parseCustomDelimiter(String input, List<String> delimiters) {
        // "//" 와 "\n" 사이의 문자들만 추출합니다.
        Matcher matcher = Pattern.compile("//(.*?)\\\\n").matcher(input);

        if (!matcher.find()) {
            return input;
        }

        String customDelimiter = matcher.group(1).trim();
        if (!customDelimiter.isEmpty()) {
            delimiters.add(customDelimiter);
        }

        return input.replaceFirst("//" + Pattern.quote(customDelimiter) + "\\\\n", "");
    }

}
