package calculator;
import java.math.BigInteger;
import java.util.*;

public class Calculator {
    private final char[] calcChars;
    private final char[] delimiters;
    private BigInteger total;

    public Calculator(){
        this.calcChars = new char[128];
        this.delimiters = new char[128];
        this.total = BigInteger.ZERO;
    }

    public void setCalculatorChars(char... calcChars){
        for (final char calcChar : calcChars){
            this.calcChars[calcChar] = calcChar;
        }
    }

    public void setDefaultDelimiters(char... delimiters){
        for (final char delimiter : delimiters){
            this.delimiters[delimiter] = delimiter;
        }
    }

    public BigInteger run(String input){
        combineNumber(new BigInteger("10"), 0, BigInteger.ZERO, input);

        return total;
    }

    private void combineNumber(BigInteger increase, int index, BigInteger result, String input){
        if (index >= input.length()){
            total = total.add(result);
            return;
        }

        char inputChar = input.charAt(index);
        if (calcChars[inputChar] == 0){
            if (delimiters[inputChar] == 0){
                throw new IllegalArgumentException("구분자 뒤에 입력값이 잘못 되었습니다");
            }
            total = total.add(result);
            result = BigInteger.ZERO;
        }
        else{
            BigInteger inputCharValue = new BigInteger(String.valueOf(inputChar - '0'));
            result = result.multiply(increase).add(inputCharValue);
        }

        combineNumber(increase, index + 1, result, input);
    }
}