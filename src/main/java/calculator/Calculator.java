package calculator;

/**
 * 문자열 덧셈 계산기 클래스
 * 입력 문자열을 파싱하고 숫자 합계를 계산
 */
public class Calculator {

    // 기본 구분자: 쉼표(,)와 콜론(:)
    private static final String DEFAULT_DELIMITERS = ",:";

    /**
     * 입력 문자열을 받아 계산 후 합계를 반환
     *
     * @param input 사용자가 입력한 문자열
     * @return 숫자 합계
     * @throws IllegalArgumentException 잘못된 입력일 경우 발생
     */
    public static int calculate(String input) {
        // 입력이 null 또는 빈 문자열이면 0 반환
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiters = DEFAULT_DELIMITERS; // 사용할 구분자
        String numbersPart = input; // 숫자 부분 문자열

        // 커스텀 구분자 처리: "//<delimiter>\n<숫자문자열>"
        if (input.startsWith("//")) {
            int delimiterEndIndex = input.indexOf("\n");
            if (delimiterEndIndex == -1) {
                // NsTest에서는 "\n"이 실제 개행이 아닌 "\\n"으로 들어올 수 있음
                delimiterEndIndex = input.indexOf("\\n");
                if (delimiterEndIndex == -1) {
                    throw new IllegalArgumentException("잘못된 커스텀 구분자 형식");
                }
            }
            delimiters = input.substring(2, delimiterEndIndex);
            numbersPart = input.substring(delimiterEndIndex + (input.charAt(delimiterEndIndex) == '\\' ? 2 : 1));
        }

        // 구분자를 기준으로 문자열을 토큰 배열로 분리
        String[] tokens = splitNumbers(numbersPart, delimiters);

        // 합계를 계산
        int sum = 0;
        for (String token : tokens) {
            if (token.trim().isEmpty()) {
                throw new IllegalArgumentException("잘못된 입력 형식");
            }

            int number;
            try {
                // 문자열을 정수로 변환
                number = Integer.parseInt(token.trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
            }

            // 음수 검증
            if (number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다.");
            }

            sum += number;
        }

        return sum;
    }

    /**
     * 문자열을 지정한 구분자를 기준으로 분리
     *
     * @param numbersPart 숫자 문자열
     * @param delimiters  구분자 문자열 (여러 문자 가능)
     * @return 숫자 토큰 배열
     */
    private static String[] splitNumbers(String numbersPart, String delimiters) {
        // 정규식 특수문자를 이스케이프 처리 후 구분자 패턴 생성
        String regex = "[" + delimiters.replaceAll("([\\[\\]\\^\\-\\\\])", "\\\\$1") + "]";
        // 구분자를 기준으로 문자열 분리
        return numbersPart.split(regex);
    }
}
