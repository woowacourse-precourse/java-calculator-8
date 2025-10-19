package calculator;

import calculator.controller.CalculatorController;
import calculator.model.StringCalculator;
import calculator.view.InputHandler;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {

        CalculatorController calculatorController = new CalculatorController();

        calculatorController.calculate();
    }
}