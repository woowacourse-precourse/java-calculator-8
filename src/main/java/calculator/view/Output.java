package calculator.view;

public class Output
{
    public void init()
    {
        System.out.println(Message.INIT.getMessage());
    }

    public void printResult(int result)
    {
        System.out.println(Message.RESULT.getMessage() + Message.COLONS.getMessage() + result);
    }
}
