package calculator.model;

import calculator.view.*;

public class Separator
{
    Validation validation = new Validation();

    public int sumInput(String input)
    {
        String separators = ",|:";
        if(hasCustomSeparator(input))
        {
            String[] datas = returnCustomSeparator(input, separators);
            input = datas[0];
            separators = datas[1];
        }

        return sumString(doSeparator(input, separators));
    }

    public boolean hasCustomSeparator(String input)
    {
        return input.startsWith("//");
    }

    public String[] returnCustomSeparator(String input, String separator)
    {
        int endIndex = input.indexOf("\\n");
        if(endIndex != -1)
        {
            separator += "|" + input.substring(2, endIndex);
            input = input.substring(endIndex + 2);

            return new String[]{input, separator};
        }
        else
        {
            throw new IllegalArgumentException("[Error]커스텀 구분자가 잘못 되었습니다.");
        }

    }

    public String[] doSeparator(String input, String separator)
    {
        return input.split(separator);
    }

    public int sumString(String[] strings)
    {
        int sum = 0;
        for(String string : strings)
        {
            sum += Integer.parseInt(string);
        }
        return sum;
    }
}
