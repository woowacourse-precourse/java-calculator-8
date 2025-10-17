package calculator.view;

import java.util.Scanner;

public class InputHandler {
    private Scanner scanner;

    public InputHandler(Scanner scanner){
        this.scanner = scanner;
    }

    public String getInput(){
        System.out.println("Please enter a string to add.");

        return scanner.nextLine();
    }
}
