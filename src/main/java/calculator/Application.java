package calculator;

import java.io.IOException;

import calculator.controller.CalcController;

public class Application {
    public static void main(String[] args) throws IOException {
        CalcController calcController = new CalcController();
        calcController.execute();
    }
}
