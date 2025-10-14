package calculator;

import camp.nextstep.edu.missionutils.Console;

/**
 * <h2>입력 클래스</h2>
 * 구분자와 입력값을 관리하는 도메인 클래스입니다.
 *
 * @author Jaeik
 * @since 2025.10.14
 */
public class Input {
    private String separator = "[,:]"; // 구분자 초기값은 기본 구분자
    private String inputString = Console.readLine(); // 입력값

    public String getSeparator() {
        return separator;
    }

    public String getInputString() {
        return inputString;
    }

    public void setSeparator(String separator) {
        this.separator = separator;
    }

    public void setInputString(String inputString) {
        this.inputString = inputString;
    }
}
