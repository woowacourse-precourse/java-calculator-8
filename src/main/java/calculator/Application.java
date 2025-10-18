package calculator;

import calculator.*;

public class Application {
    public static void main(String[] args) {
        // InputFromUser 객체 생성
        InputFromUser inputView = new InputFromUser();
        // readExpression 호출, InputExpression 객체 생성
        InputExpression expression = inputView.readExpression();
        // StringAddCalculator 객체 생성
        StringAddCalculator calculator = new StringAddCalculator();
        // expression을 사용하여 sum 계산
        int sum = calculator.calculate(expression);
        System.out.println("결과 : " + sum);
    }
}