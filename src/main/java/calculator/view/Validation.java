package calculator.view;

import java.util.Objects;

public class Validation
{
    //입력이 빈 문자열인지 검증
    public boolean isEmpty(String input)
    {
        if(Objects.equals(input, ""))
        {
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage()+ErrorMessage.EMPTY.getMessage());
        }
        return false;
    }

    //구분자 사이에 숫자가 없는 경우
    public boolean withoutNumber(String[] inputs)
    {
        for(String input : inputs)
        {
            if(Objects.equals(input, ""))
                throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() + ErrorMessage.WITHOUTNUMBER.getMessage());
        }
        return false;
    }

    //입력이 음수인 경우
    public boolean isNegative(int input)
    {
        if(input<0)
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() + ErrorMessage.NEGATIVE.getMessage());
        return false;
    }

    //구분자 외의 문자가 있는 경우
    public int isString(String input)
    {
        int temp;
        try
        {
            temp = Integer.parseInt(input);
        }
        catch (NumberFormatException e)
        {
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() + ErrorMessage.STRING.getMessage());
        }
        return temp;
    }

    //커스텀 구분자가 시작은 했으나 끝을 만들지 않은 경우
    public boolean withoutEnd(int input)
    {
        if(input == -1)
            throw new IllegalArgumentException(ErrorMessage.ERROR.getMessage() + ErrorMessage.WITHOUTEND.getMessage());

        return false;
    }
}
