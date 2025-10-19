package calculator;


import java.util.ArrayList;
import java.util.List;

/**
 * 숫자 파서 Class
 * 수식에서 Delimiter로 문자열들을 분리,
 * 각 문자열을 숫자로 변환 검증,
 * 음수 검증,
 * 완료 후 숫자 리스트 반환
 */
public final class NumberParser {


    public NumberParser() {

    }


    /**
     * 들어온 표현식과 Delimiter를 이용하여서,
     * 표현식을 Delimiter로 분리하고,
     * 각 항목을 숫자로 변환하고,
     * 반환하는 메서드
     * - 빈 문자열일 경우, 0이 담긴 리스트 반환
     * - 숫자가 아닌 항목이 있을 경우, IllegalArgumentException 예외 발생
     * - 음수가 있을 경우, IllegalArgumentException 예외 발생
     * @param delimiter Delimiter 객체
     * @param expression 수식 문자열
     * @return 숫자 리스트
     * @throws IllegalArgumentException 숫자가 아닌 항목, 음수가 있을 경우
     */
    public static List<Integer> parsePositiveInts(Delimiter delimiter, String expression) {
        // 빈 문자열이 수식일 경우, 0이 담긴 리스트 반환
        if (expression == null || expression.isEmpty()) {
            return List.of(0);
        }

        // Delimiter로 수식 분리
        String[] tokens = delimiter.split(expression);

        // 각 항목을 숫자로 변환 후 검증 성공 시 보관할 List
        List<Integer> numbers = new ArrayList<>();

        // Loop 진행
        for (String token : tokens){

            int n;
            try {
                n = Integer.parseInt(token);
            } catch (NumberFormatException e) {
                // 숫자가 아닌 항목이 있을 경우, 예외 발생
                throw new IllegalArgumentException("숫자가 아닌 항목이 있습니다: " + token);
            }

            if (n < 0) {
                // 음수가 있을 경우, 예외 발생
                throw new IllegalArgumentException("음수가 있습니다: " + n);
            }

            // 검증 통과 시, List에 추가
            numbers.add(n);
        }



        // 숫자가 들어있는 List 반환
        return numbers;
    }




}
