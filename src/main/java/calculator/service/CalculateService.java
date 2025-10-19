package calculator.service;

import calculator.common.Body;
import calculator.dto.ParseResultDto;
import calculator.model.Delimiters;
import calculator.model.Numbers;
import calculator.utils.ExtractionUtil;
import calculator.utils.NumbersParser;
import java.math.BigDecimal;
import java.util.List;

public class CalculateService {
    public BigDecimal calculate(final String rawInput) {
        ParseResultDto parsed = ExtractionUtil.parse(rawInput);

        Delimiters delimiters = new Delimiters(parsed.getDelimiters(), parsed.getSplitRegex());
        Body body = new Body(parsed.getBody().value());

        List<BigDecimal> numbersList = NumbersParser.parse(body, delimiters);

        Numbers numbers = Numbers.of(numbersList);
        return numbers.sum();
    }
}
