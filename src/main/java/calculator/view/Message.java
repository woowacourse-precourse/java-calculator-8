package calculator.view;

public enum Message
{
    INIT("덧셈할 문자열을 입력해 주세요."),
    RESULT("결과"),
    COLONS(" : ");

    private final String message;

    Message(String message)
    {
        this.message = message;
    }

    public String getMessage()
    {
        return message;
    }
}
