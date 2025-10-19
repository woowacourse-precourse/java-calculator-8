package calculator.conversion;

import calculator.common.Token;
import calculator.common.ConvertedNumberList;

import java.util.List;

//양의 실수 변환 정책
public class PositiveFloatPolicy implements ConversionPolicy {
    @Override
    public ConvertedNumberList convert(Token token) {
        List<Double> values = token.getValues().stream()
                .map(this::parseToken)
                .toList();
        return new ConvertedNumberList(values);
    }
    
    private double parseToken(String tokenValue) {
        PositiveFloat number = new PositiveFloat(tokenValue);
        return number.toDouble();
    }
}

