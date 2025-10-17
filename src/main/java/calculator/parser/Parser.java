package calculator.parser;

import static calculator.io.Output.exception;

public class Parser {

    private String val;
    private String[] token;
    private String basicDelimiter = ",:"; // 기본 구분자 (,) 또는 (:)

    public Parser(String val) {
        this.val = val;
    }

    // 커스텀 구분자, 기본 구분자 판별 여부
    public void isCustomDelimiterFormat() {
        if (val.startsWith("//")) {
            customParser();
        }
        parse();
    }

    // 기본 구분자에 커스텀 구분자를 더하기
    private void customParser() {
        boolean isException = false;
        String customD = ""; // 커스텀 구분자

        if (val.startsWith("\\n", 3)) { // 인덱스 3부터 \n을 찾으면 구분자는 한 글자 만족.
            customD = val.substring(2, 3);

            // 커스텀 구분자가 숫자이면 안됨. 올바른 계산이 안됨.
            try {
                Integer.valueOf(customD);
                isException = true;
            } catch (NumberFormatException e) {
                // 숫자가 아니면 정상 → 그대로 사용 가능
            }

            val = val.substring(5);
        } else {
            isException = true;
        }

        if (isException) {
            exception("커스텀 구분자 양식이 올바르지 않습니다.");
        }
        basicDelimiter += customD;
    }

    private void parse() {
        token = val.split("[" + basicDelimiter + "]");
    }

    public String getVal() {
        return val;
    }

    public String[] getToken() {
        return token;
    }
}
