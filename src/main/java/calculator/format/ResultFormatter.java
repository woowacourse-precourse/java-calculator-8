package calculator.format;

import calculator.common.Result;

// 결과형식 출력 인터페이스
public interface ResultFormatter {
    String format(Result result);
}