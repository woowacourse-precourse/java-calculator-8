package calculator;

public class Application {
    public static void main(String[] args) {

        Calculator calculator = new Calculator();
        try{
            calculator.startCalculator();
        }catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            throw e;
        }
    }
}
