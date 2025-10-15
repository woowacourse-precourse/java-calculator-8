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
 * @since 2025.10.14
 */
public class InputService {

    private final Pattern customPattern = Pattern.compile("^//(.)\\n(.*)$"); // 커스텀 형식의 정규식 패턴

    /**
     * <h3>입력 프로세스</h3>
     * 입력에 대한 프로세스를 오케스트레이션합니다.
     *
     * @return Number 배열
     * @author Jaeik
     * @since 2025.10.14
     */
    public Number[] inputProcess() {
        String rowInputString = Console.readLine(); // 입력
        Input input = extractCustomDelimiter(rowInputString); // 커스텀 구분 및 입력도메인 반환
        input.validateInputPattern(); // 문자열 검증
        String[] parsedTokens = input.parseStringInput(); // 문자 파싱
        return parseNumbers(parsedTokens);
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

    /**
     * <h3>숫자 파싱</h3>
     * <p>문자열 배열을 Number 배열로 변환합니다.</p>
     *
     * @param parsedTokens 문자열 배열
     * @return Number 파싱된 숫자 배열
     * @author Jaeik
     * @since 2025.10.15
     */
    private Number[] parseNumbers(String[] parsedTokens) {
        Number[] numbers = new Number[parsedTokens.length];

        try {
            int index = 0;
            for (String parsedToken : parsedTokens) { // 파싱
                numbers[index++] = parseAndValidateSingleToken(parsedToken); // 검증
            }
        } catch (NumberFormatException e) {
            return ExceptionGenerator.throwException("숫자 형식이 맞지 않습니다.");
        }

        return numbers;
    }

    /**
     * <h3>숫자 검증</h3>
     * <p>공백, 정밀도, 검증을 수행합니다.</p>
     * <p>15자리 이상은 BigDecimal, 미만은 double로 변환합니다.</p>
     *
     *
     * @param parsedToken 파싱된 문자열
     * @return Number 숫자 객체
     * @author Jaeik
     * @since 2025.10.15
     */
    private Number parseAndValidateSingleToken(String parsedToken) {
        String trimmedToken = parsedToken.trim(); // 공백 제거

        if (trimmedToken.isEmpty()) { // 공백 검증
            return  0.0;
        }

        if (trimmedToken.length() >= 15) {  // 정밀도 검증 15자리 이상이면 BigDecimal 사용
            return validateAndConvertBigDecimal(trimmedToken);
        } else {
            return validateAndConvertDouble(trimmedToken);
        }
    }

    /**
     * <h3>BigDecimal 검증</h3>
     * BigDecimal의 경우 양수 검증과 숫자 크기 검증을 시행합니다.
     *
     * @param trimmedToken 공백이 제거된 문자열
     * @return BigDecimal 객체
     * @author Jaeik
     * @since 2025-10-15
     */
    private BigDecimal validateAndConvertBigDecimal(String trimmedToken) {
        BigDecimal decimal = new BigDecimal(trimmedToken);

        if (decimal.compareTo(BigDecimal.ZERO) <= 0) { // 양수 검증
            return ExceptionGenerator.throwException("양수만 입력할 수 있습니다.");
        }

        if (decimal.compareTo(new BigDecimal(Double.MAX_VALUE)) > 0) { // 숫자 크기 검증
            return ExceptionGenerator.throwException("너무 큰 숫자입니다.");
        }

        return decimal;
    }

    /**
     * <h3>double 검증</h3>
     * double의 경우 숫자 크기 검증을 시행합니다.
     *
     * @param trimmedToken 공백이 제거된 문자열
     * @return double 숫자
     * @author Jaeik
     * @since 2025-10-15
     */
    private double validateAndConvertDouble(String trimmedToken) {
        double value = Double.parseDouble(trimmedToken);

        if (value <= 0) { // 숫자크기 검증
            return ExceptionGenerator.throwException("양수만 입력할 수 있습니다.");
        }

        return value;
    }
}
