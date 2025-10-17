package calculator;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Input input = new Input();
        Searcher searcher = new Searcher();

        input.readLine();
        searcher.excute(input.getStr());
    }
}
