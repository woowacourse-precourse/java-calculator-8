package calculator;

import java.util.Scanner;

public class InputReader {


    public String readInput(String prompt) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // try-with-resources 구문
        try (Scanner scanner = new Scanner(System.in)) {
            return scanner.nextLine();
        }
    }
}