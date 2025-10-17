package calculator.service;

import calculator.Valid.NumberFormatValid;
import calculator.domain.Delimiter;
import calculator.domain.DelimiterFactory;
import calculator.extractor.NumberExtractor;
import java.util.List;

public class CalculatorService {

    private final DelimiterFactory delimiterFactory;
    private final NumberFormatValid numberFormatValid;
    private final NumberExtractor numberExtractor;

    public CalculatorService() {
        this.delimiterFactory = new DelimiterFactory();
        this.numberFormatValid = new NumberFormatValid();
        this.numberExtractor = new NumberExtractor();
    }

    public long getSum(String readData){

        List<Delimiter> delimiters = delimiterFactory.getDelimiters(readData);

        numberFormatValid.customDelimiterCheck(delimiters, readData);

        List<Long> numbers = numberExtractor.parseNumber(delimiters, readData);

        return sum(numbers);
    }

    private long sum(List<Long> numbers) {
        long sum = 0;
        for (Long number : numbers) {
            sum += number;
        }
        return sum;
    }
}
