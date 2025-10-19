package calculator.parsing.body;

import calculator.common.Token;
import calculator.common.ParsedHeader;

// 문자열을 구분자로 스캐닝하는 정책 인터페이스
public interface ScanningPolicy {

    Token scan(ParsedHeader parsedHeader);

}