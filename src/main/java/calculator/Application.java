package calculator;

import java.util.Scanner;

import calculator.controller.CalculatorController;
import calculator.domain.StringAddCalculator;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        new CalculatorController().run();

    }
}
