package calculator;

import calculator.Controller.StringController;
import calculator.View.StringView;

public class Application {
    public static void main(String[] args) {
        StringController calculator =  new StringController();
        try {
            calculator.StartProcess(StringController.Input());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
