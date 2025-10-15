package calculator;

import java.util.List;

// Facade 패턴
// Preprocessor -> InputParser -> SumCalculator
public class StringCalculator {
    private Preprocessor preprocessor;
    private InputParser parser;
    private SumCalculator calculator;

    public StringCalculator() {
        this.preprocessor = new Preprocessor();
        this.parser = new InputParser();
        this.calculator = new SumCalculator();
    }

    //문자열을 입력받아 덧셈 결과를 반환
    public int calculate(String input) {
        // 1. 전처리 (입력 해석)
        Preprocessor.PreprocessResult preprocessed = preprocessor.preprocess(input);

        // 2. 파싱 (데이터 변환)
        List<Integer> numbers = parser.parse(preprocessed);

        // 3. 계산
        return calculator.sum(numbers);
    }
}