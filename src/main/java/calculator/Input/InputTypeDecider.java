package calculator.Input;

import calculator.parser.*;

public class InputTypeDecider {  //커스텀 구분자를 사용했는지 검증하는 클래스
    public int[] processInput(String input) {

        // '\\n'이 '\n' 문자열로 인식될 수 있도록 변환
        input = input.replace("\\n", "\n");
        Parser parser;

        // 빈 문자열 처리: 즉시 0 반환
        if (input == null || input.isBlank()) {
            return new int[]{0};
        }

        if (input.startsWith("//")) { // '//'으로 시작할 시, 커스텀 구분자 parser 호출
            parser = new CustomDelimiterParser();
        } else if (Character.isDigit(input.charAt(0))) { //숫자로 시작할 시, Default 구분자 parser 호출
            parser = new DefaultDelimiterParser();
        } else {
            // '//'로 시작하지도, 숫자로 시작하지도 않을 경우 에러 반환
            throw new IllegalArgumentException("잘못된 입력 형식입니다.");
        }

        return parser.parse(input);
    }
}
