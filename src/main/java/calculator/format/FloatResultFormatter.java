package calculator.format;

import calculator.common.Result;

//실수 결과 포멧팅 구현체
public class FloatResultFormatter implements ResultFormatter {
    @Override
    public String format(Result result) {
        return String.format("결과 : %.6f", result.getValue());
    }
}