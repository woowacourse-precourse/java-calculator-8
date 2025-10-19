package calculator.conversion;

import calculator.common.ConvertedNumberList;
import calculator.common.Token;

//토큰을 숫자리스트로 변환하는 정책 인터페이스
public interface ConversionPolicy {
    ConvertedNumberList convert(Token token);
}

