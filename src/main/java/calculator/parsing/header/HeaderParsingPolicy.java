package calculator.parsing.header;

import calculator.common.ParsedHeader;

//헤더 파싱 정책 인터페이스
public interface HeaderParsingPolicy {
    ParsedHeader parse(String input);
}
