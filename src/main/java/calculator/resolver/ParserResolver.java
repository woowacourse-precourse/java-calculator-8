package calculator.resolver;

import calculator.domain.CustomParser;
import calculator.domain.DefaultParser;
import calculator.domain.Parser;

public class ParserResolver {

    public Parser resolve(String input) {
        
        input = input.replace("\\n", "\n");
        
        // 입력값이 커스텀 문자열일 경우 (//로 시작하고 \n이 포함된 경우)
        if (input.startsWith("//") && input.contains("\n")) {
            return new CustomParser();
        }
        
        // 기본 구분자 패턴
        return new DefaultParser();
    }
}
