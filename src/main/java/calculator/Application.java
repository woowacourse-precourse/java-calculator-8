package calculator;

import calculator.view.InputHandler;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        InputHandler inputHandler = new InputHandler(new Scanner(System.in));

        String input = inputHandler.getInput();

        System.out.println(input + " ok");
    }
}
