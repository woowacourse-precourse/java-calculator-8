package calculator;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class InputHandler {
    private Scanner scanner = new Scanner(System.in);

    public String getInputString(){
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        try {
            return scanner.nextLine();
        } catch(NoSuchElementException e){
            return "";
        }
    }

    public void closeScanner(){
        scanner.close();
    }

}
