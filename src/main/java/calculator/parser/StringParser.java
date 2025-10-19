package calculator.parser;

import java.util.ArrayList;
import java.util.List;

/**
 * 문자열을 변환해주는 클래스
 */
public class StringParser {

    // 숫자 영역을 숫자 리스트로 변환
    public static List<Integer> toNumber(String numberPart, String separator) {

        List<Integer> result = new ArrayList<>();

        // 숫자 영역 문자열을 구분자를 통한 분리
        String[] tokens = numberPart.split(separator);

        // 구분된 토큰들이 빈값 또는 숫자가 아닌경우를 검증 후 리스트에 추가
        for (String token : tokens) {
            if (token.isEmpty()) continue; // 빈 값은 무시
            try {
                result.add(Integer.parseInt(token));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
            }
        }

        return result;
    }
}
