package calculator;

import java.util.Scanner;

public class InputHandler {
    private Scanner scanner = new Scanner(System.in);

    public String getInputString(){
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return scanner.nextLine();
    }

    public boolean isEmpty(String str){
        if(str.isEmpty()){
            System.out.print("0");
            return true;
        }
        return false;
    }

    public void closeScanner(){
        scanner.close();
    }

}
