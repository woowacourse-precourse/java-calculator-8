package calculator.view;

import java.util.Scanner;

public class InputView {

    public static final Scanner scanner = new Scanner(System.in);

    public static String inputString() {
        System.out.println("덧셈할 문자열을 입력해주세요");

        return scanner.nextLine();
    }

}
