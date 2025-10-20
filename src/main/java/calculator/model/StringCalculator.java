package calculator.model;

import java.util.Arrays;
import java.util.stream.Collectors;

// 핵심 로직 클래스.
public class StringCalculator {
    private final DelimiterExtractor extractor = new DelimiterExtractor();
    private final Parser parser = new Parser();
    private String input = "";
    private String customDelimiter = "";

    public StringCalculator(String input) {
        this.input = input;
    }

    public int calculate(){
        String[] strArr;
        int sum = 0;

        if (input != null && !input.isBlank()){

            if (extractor.hasCustomDelimiter(input)){
                customDelimiter = extractor.getCustomDelimiter(input);
                input = extractor.stripCustomDelimiterHeader(input);
            }

            strArr = parser.splitByDelimiters(input, customDelimiter);

            for (String s : strArr){
                if (s.isEmpty()){
                    continue;
                }

                int temp = Integer.parseInt(s);

                try {
                    validatePositiveNumber(temp);
                } catch (IllegalArgumentException error){
                    System.out.println(error.getMessage());
                    throw error;
                }

                sum += Integer.parseInt(s);
            }

            return sum;

        } else {
            System.out.println("input is empty");
        }

        return 0;
    }

    public void validatePositiveNumber(int number){
        if (number <= 0){
            throw new IllegalArgumentException("[Error] 양수만 입력할 수 있습니다.");
        }
    }

}