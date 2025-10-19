package calculator.model;

import calculator.view.*;

import java.util.Objects;

public class Separator
{
    Validation validation = new Validation();

    public int sumInput(String input)
    {
        if(Objects.equals(input, ""))
        {
            return 0;
        }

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

        validation.withoutEnd(endIndex);

        separator += "|" + input.substring(2, endIndex);
        input = input.substring(endIndex + 2);

        return new String[]{input, separator};


    }

    public String[] doSeparator(String input, String separator)
    {
        String[] result = input.split(separator);
        validation.withoutNumber(result);
        return result;
    }

    public int sumString(String[] strings)
    {
        int sum = 0;
        int temp;

        for(String string : strings)
        {
            temp = validation.isString(string);
            validation.isNegative(temp);
            sum += temp;
        }
        return sum;
    }
}
