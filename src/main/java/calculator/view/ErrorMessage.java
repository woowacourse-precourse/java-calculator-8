package calculator.view;

public enum ErrorMessage
{
    ERROR("[ERROR]"),
    EMPTY("빈 문자열 입니다."),
    WITHOUTNUMBER("구분자 사이에 숫자가 입력되지 않았습니다."),
    NEGATIVE("음수의 입력입니다."),
    WITHOUTEND("커스텀 구분자를 마치지 않았습니다."),
    STRING("숫자가 입력되어야 하나 문자가 입력되었습니다.");

    private final String message;

    ErrorMessage(String message)
    {
        this.message = message;
    }

    public String getMessage()
    {
        return message;
    }
}
