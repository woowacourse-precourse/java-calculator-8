package calculator.domain.service;

// 컨트롤러와 계산기를 연결하는 상위 계층
public class StringCalculatorService {
    private final StringCalculator calculator;

    public StringCalculatorService() {
        ParsingService parsing = new ParsingService();
        ValidationService validation = new ValidationService();
        SumService sum = new SumService();
        this.calculator = new StringCalculator(parsing, validation, sum);
    }

    /** DI 생성자 (테스트/확장용) */
    public StringCalculatorService(StringCalculator calculator) {
        this.calculator = calculator;
    }

    public long calculate(String rawInput) {
        return calculator.add(rawInput);
    }
}
