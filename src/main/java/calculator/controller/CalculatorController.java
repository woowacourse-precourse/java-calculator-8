package calculator.controller;

import camp.nextstep.edu.missionutils.Console;
import calculator.domain.StringAddCalculator;

public class CalculatorController {
    private final StringAddCalculator calculator = new StringAddCalculator();

    public void run() {
        try{
            String input = Console.readLine();
            int result = calculator.add(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e){
            System.out.println("[ERROR]" + e.getMessage());
            throw e;
        }finally {
            Console.close();
        }
    }
}
