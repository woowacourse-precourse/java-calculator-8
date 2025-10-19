package calculator.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.Scanner;

public class InputHandler {

    public String getInput(){

        System.out.println("Please enter a string to add.");

        return Console.readLine();
    }
}