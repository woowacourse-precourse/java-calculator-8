package calculator;

public class Application {
    public static void main(String[] args) {
        // 의존성 주입: 각 객체의 책임을 명확히 분리
        NumberValidator validator = new NumberValidator();
        InputParser parser = new InputParser(validator);
        StringCalculator calculator = new StringCalculator(parser);
        InputOutput io = new InputOutput();

        // 입력 받기
        String input = io.readInput();

        // 계산 수행
        int result = calculator.calculate(input);

        // 결과 출력
        io.printResult(result);
    }
}
