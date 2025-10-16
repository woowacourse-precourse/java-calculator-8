package calculator;

public class Calculator {

    public int sum(String inputStr) {
        DelimiterParser delimiterParser = new DelimiterParser();
        int[] numbers = delimiterParser.splitNumbers(inputStr);

        int answer = 0;
        if (numbers != null) {
            for (int n : numbers) {
                answer += n;
            }
        }

        return answer;
    }
}
