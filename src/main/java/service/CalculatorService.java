package service;

import domain.Delimiter;
import dto.CalculatorRequest;
import view.ConsoleOutput;

import java.util.regex.Pattern;

public class CalculatorService {


    static final String pattern = "^\\d+([,:]\\d+)*$";
    static final String customPattern = "^//(.)\\\\n\\d+(\\1\\d+)*$";

    private final Delimiter delimiter;

    public CalculatorService(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    public int calculate(CalculatorRequest calculatorRequest) {

        String input = calculatorRequest.getInput();

        if (input.startsWith("//")) {
            boolean matches = Pattern.matches(customPattern, input);
            if (!matches) throw new IllegalArgumentException("입력 형식 오류입니다.");

            String numPart = input.substring(5);

            String[] split = numPart.split(delimiter.getValue());

            int sum = 0;
            for (String s : split) {
                sum += Integer.parseInt(s);
            }

            System.out.println("결과 : " + sum);
            return sum;

        }

        boolean matches = Pattern.matches(pattern, input);

        if (!matches) throw new IllegalArgumentException("입력 형식 오류입니다.");


        delimiter.updateValue(input.substring(2, 3));

        String[] numbers = input.split("[,:]");
        int sum = 0;
        for (String number : numbers) {
            sum += Integer.parseInt(number);
        }
        return sum;

    }
}
