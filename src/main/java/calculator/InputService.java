package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.math.BigDecimal;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <h2>입력 서비스 클래스</h2>
 * 입력에 대한 절차를 진행합니다.
 *
 * @author Jaeik
 * @since 2025.10.15
 */
public class InputService {

    private final Pattern customPattern = Pattern.compile("^//(.)\\n(.*)$"); // 커스텀 형식의 정규식 패턴

    /**
     * <h3>입력 프로세스</h3>
     * 입력에 대한 프로세스를 오케스트레이션합니다.
     *
     * @return Number 배열
     * @author Jaeik
     * @since 2025.10.15
     */
    public Number[] inputProcess() {
        String rowInputString = Console.readLine(); // 입력
        Input input = extractCustomDelimiter(rowInputString); // 커스텀 구분 및 입력도메인 반환
        input.validateInputPattern(); // 문자열 검증
        String[] parsedTokens = input.parseStringInput(); // 문자 파싱
        NumberParser numberParser = new NumberParser(); // 숫자 파싱 객체 호출
        return numberParser.parseNumbers(parsedTokens);
    }

    /**
     * <h3>커스텀 구분자 식별</h3>
     * 커스텀 유무를 식별하고 입력 객체를 반환합니다.
     *
     * @param inputString 사용자가 입력한 문자열
     * @return Input 입력 객체
     * @author Jaeik
     * @since 2025-10-15
     */
    private Input extractCustomDelimiter(String inputString) {
        Matcher matcher = customPattern.matcher(inputString);
        if (matcher.matches()) { // 커스텀 형식인지 확인
            return Input.createCustomInput(matcher.group(1), matcher.group(2)); // 커스텀 패턴으로 입력 객체 생성
        } else {
            return Input.createDefaultInput(inputString); // 기본 입력 객체 생성
        }
    }
}
