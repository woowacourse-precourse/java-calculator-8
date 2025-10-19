package calculator.service;

import calculator.Valid.DelimiterFormatValid;
import calculator.Valid.NumberFormatValid;
import calculator.domain.Delimiter;
import calculator.domain.DelimiterFactory;
import calculator.extractor.NumberExtractor;

import java.util.List;

public class CalculatorService {

    private final DelimiterFactory delimiterFactory;
    private final NumberFormatValid numberFormatValid;
    private final NumberExtractor numberExtractor;
    private final DelimiterFormatValid delimiterFormatValid;

    public CalculatorService() {
        this.delimiterFactory = new DelimiterFactory();
        this.numberExtractor = new NumberExtractor();
        this.numberFormatValid = new NumberFormatValid();
        this.delimiterFormatValid = new DelimiterFormatValid();
    }

    public long getSum(String readData) {

        // 입력 문자열 중 커스텀 구분자가 있는 형식 구조 검증
        delimiterFormatValid.checkCustomDelimiterFormat(readData);

        List<Delimiter> delimiters = delimiterFactory.getDelimiters(readData);

        numberFormatValid.customDelimiterCheck(delimiters, readData);

        List<Long> numbers = numberExtractor.parseNumber(delimiters, readData);

        return sum(numbers);
    }

    private long sum(List<Long> numbers) {
        long sum = 0;
        try {
            for (Long number : numbers) {
                sum = Math.addExact(sum, number);
            }
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("합한 숫자의 범위가 너무 큽니다");
        }
        return sum;
    }
}
