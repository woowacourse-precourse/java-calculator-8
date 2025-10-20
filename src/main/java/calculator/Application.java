package calculator;

public class Application {
    public static void main(String[] args) {
        InputHandler inputHandler = new InputHandler();
        DelimiterFinder delimiterFinder = new DelimiterFinder();
        NumberSeparator numberSeparator = new NumberSeparator();
        SumCalculator sumCalculator = new SumCalculator();

        //값 입력받기
        String str = inputHandler.getInputString();
        inputHandler.isEmpty(str);
        inputHandler.closeScanner();

        //구분자 찾기
        String delimiter = delimiterFinder.getDelimiter(str);

        //구분자 기준으로 숫자 분리
        int[] numbers = numberSeparator.separateStringIntoNumberByDelimiter(delimiter, str);

        //값의 합을 계산
        int sum = sumCalculator.calcSum(numbers);

        System.out.println("결과 : " + sum);
    }
}
