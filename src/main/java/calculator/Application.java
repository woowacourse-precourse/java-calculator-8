package calculator;

import calculator.view.*;
import calculator.model.*;

public class Application
{
    public static void main(String[] args)
    {
        Input input = new Input();
        Output output = new Output();

        Separator separator = new Separator();

        output.init();
        String readline = input.ReadLine();
        int result = separator.sumInput(readline);
        output.printResult(result);
    }
}
