package calculator.factory;

import calculator.domain.CustomParser;
import calculator.domain.DefaultParser;
import calculator.domain.Parser;

public class ParserFactory {

    public static Parser generateParser(String input){ // 정적 메서드로 구현
        if(input.startsWith("//")){ // 입력값이 커스텀 문자열일 경우
            return new CustomParser();
        }
        return new DefaultParser();
    }
}
