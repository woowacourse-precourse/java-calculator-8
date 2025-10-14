package calculator.view;

public class ApplicationOutputWriter {

    public void write(final String message) {
        System.out.println(message);
    }

    public void writeInputMessage() {
        write("덧셈할 문자열을 입력해 주세요.");
    }

    public void writeResultMessage(final long result) {
        write("결과 : " + result);
    }
}
