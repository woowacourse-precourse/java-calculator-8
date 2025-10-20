package calculator.view;

/**
 * 사용자 입력을 전처리하는 클래스
 */
public class UserInput {
    private final String raw;

    public UserInput(String raw) {
        this.raw = raw;
    }

    public String proceed() {
        return raw.replace("\\n", "\n");
        // \n 이외의 다양한 이스케이프 시퀀스를 처리할 있음
    }

}
