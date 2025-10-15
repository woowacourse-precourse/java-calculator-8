package calculator.view;

import camp.nextstep.edu.missionutils.Console;

import java.util.NoSuchElementException;

public class Input
{
    public String ReadLine()
    {
        try
        {
            return Console.readLine();
        }
        catch (NoSuchElementException e)
        {
            return "";
        }
    }

}
