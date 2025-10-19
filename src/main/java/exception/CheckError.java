package exception;

public class CheckError {
    public static void checkError(String input) {

        //공백 & 기본 구분자 형식의 문자열은 정상 통과
        if (input.isEmpty() || input.matches("^[1-9][0-9]*([,:][1-9][0-9]*)*$")) {
            return;
        }
    }
}
