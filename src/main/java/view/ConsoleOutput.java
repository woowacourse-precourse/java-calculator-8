package view;

public class ConsoleOutput implements Output{
    @Override
    public void printOutput(int sum) {
        System.out.println("결과 : " + sum);
    }
}
