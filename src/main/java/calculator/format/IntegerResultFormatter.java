package calculator.format;

import calculator.common.Result;

//정수형태 포멧팅 구현체
public class IntegerResultFormatter implements ResultFormatter {
    @Override
    public String format(Result result) {
        return String.format("결과 : %d", result.getIntValue());
    }
}