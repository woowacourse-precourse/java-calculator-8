package view;

public class ConsoleOutput implements Output{

    //외부에서 생성불가
    private ConsoleOutput() {};

    public static ConsoleOutput of () {
        return new ConsoleOutput();
    }

    @Override
    public void printOutput(int sum) {
        System.out.println("결과 : " + sum);
    }
}
