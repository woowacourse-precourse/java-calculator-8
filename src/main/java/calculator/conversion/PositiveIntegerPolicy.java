package calculator.conversion;

import calculator.common.Token;
import calculator.common.ConvertedNumberList;

import java.util.List;
//양의 정수만 사용가능한 정책
public class PositiveIntegerPolicy implements ConversionPolicy {
    @Override
    public ConvertedNumberList convert(Token token) {
        //여기서 token.getValues이렇게 써도되나?
        List<Double> values = token.getValues().stream()
                .map(this::parseToken)  //여기서 토큰을 정수로 바꾸면서 유효성 검증
                .toList();
        return new ConvertedNumberList(values);
    }
    
    private double parseToken(String tokenValue) {
        PositiveInteger number = new PositiveInteger(tokenValue);
        return number.toDouble();
    }
}

