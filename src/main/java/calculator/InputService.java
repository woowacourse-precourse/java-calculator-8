package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

/**
 * <h2>입력 서비스 클래스</h2>
 * 입력을 받아 검증 및 파싱을 담당하는 클래스입니다.
 *
 * @author Jaeik
 * @since 2025.10.14
 */
public class InputService {
    private final Pattern customPattern = Pattern.compile("^//(.)\\n(.*)$"); // 커스텀 형식의 정규식 패턴
    Input input = new Input();

    /**
     * <h3>입력 프로세스</h3>
     * 입력에 대한 프로세스를 오케스트레이션합니다.
     *
     * @return String 배열
     * @author Jaeik
     * @since 2025.10.14
     */
    public long[] inputProcess() {
        extractCustomDelimiter(input.getInputString()); // 커스텀 구분
        String separator = input.getSeparator(); // 구분자 주입
        String pureInputString = input.getInputString(); // 입력값 주입
        validateInputPattern(separator, pureInputString); // 구분자 검증
        String[] parsedTokens = parseStringInput(separator, pureInputString); // 파싱
        return new long[]{1L}; // 임시 더미 값
    }

    /**
     * <h3>커스텀 구분자 식별</h3>
     *
     * @param inputString 사용자가 입력한 문자열
     * @author Jaeik
     * @since 2025-10-14
     */
    private void extractCustomDelimiter(String inputString) {
        Matcher matcher = customPattern.matcher(inputString); // 커스텀 형식인지 확인

        if (matcher.matches()) {
            input.setSeparator(matcher.group(1)); // 커스텀 구분자를 주입
            input.setInputString(matcher.group(2)); // 입력값에서 커스텀 형식 부분을 제거하고 주입
        }
    }

    /**
     * <h3>문자열 검증</h3>
     * 문자열을 검증하여 예외를 발생시킵니다.
     *
     * @param separator       구분자
     * @param pureInputString 순수한 문자열
     * @author Jaeik
     * @since 2025-10-14
     */
    private void validateInputPattern(String separator, String pureInputString) {
        if (pureInputString.isEmpty()) { // 빈 칸일 경우 0 반환을 위해 예외를 발생시키지 않음
            return;
        }

        if (!pureInputString.matches("^[0-9" + separator + "\\s]+$")) { // 각 구분자에 따른 입력값 검증
            ExceptionGenerator.throwException("입력이 잘못 되었습니다");
        }
    }

    /**
     * <h3>문자 파싱</h3>
     * 구분자로 입력값을 분해합니다.
     *
     * @param pureInputString 입력 값
     * @param separator 구분자
     * @return 구분자로 파싱한 String 배열
     * @author Jaeik
     * @since 2025.10.14
     */
    private String[] parseStringInput(String pureInputString, String separator) {
        try {
            return pureInputString.split(separator); // 각 구분자를 이용해 split
        } catch (PatternSyntaxException e) {
            return ExceptionGenerator.throwException("잘못된 구분자입니다."); // 예외 발생시 ExceptionGenerator에 전달
        }
    }
}
