package calculator.view;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * 사용자에게 입력을 받는다.
 */
public class InputView {

    private static final Scanner SCANNER = new Scanner(System.in);

    private InputView() {}

    /**
     * 문자열을 입력 받는다.
     *
     * @return 입력받은 문자열
     */
    public static String read() {
        System.out.print("덧셈할 문자열을 입력해 주세요.\n");
        return SCANNER.nextLine();
    }
}
