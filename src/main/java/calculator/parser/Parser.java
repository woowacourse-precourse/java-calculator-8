package calculator.parser;

public class Parser {

    private final String val;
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
