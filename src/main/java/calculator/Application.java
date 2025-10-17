package calculator;

import calculator.Controller.StringController;
import calculator.View.StringView;

public class Application {
    public static void main(String[] args) {
        StringController calculator =  new StringController();
        String input = StringController.Input();
        try {
            calculator.StartProcess(input);
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}
