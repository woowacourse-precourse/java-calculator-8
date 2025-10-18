package calculator;
import java.math.BigInteger;
import java.util.*;

public class Calculator {
    private final char[] calcChars;
    private char[] delimiters;
    private Pattern firstPattern;
    private Pattern lastPattern;
    private BigInteger total;

    public Calculator(){
        this.calcChars = new char[128];
        this.delimiters = new char[128];
        this.total = BigInteger.ZERO;
    }

    public void setCustomDelimiterPattern(String first, String last){
        firstPattern = new Pattern(first);
        lastPattern = new Pattern(last);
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
        int begin = 0;
        int end = 0;

        if (firstPattern.matchFirst(input)) {
            begin = firstPattern.getLength();
            end = lastPattern.matchIndex(input, begin);

            if (end == -1) {
                throw new IllegalArgumentException("처음 패턴은 맞지만 마지막 패턴은 맞지않습니다");
            }

            String delimitersStr = input.substring(begin, end);

            if (delimitersStr.isEmpty()) {
                throw new IllegalArgumentException("패턴은 맞지만 구분자가 없습니다");
            }

            this.delimiters = new char[128];
            for (int i = 0; i < delimitersStr.length(); i++){
                this.delimiters[delimitersStr.charAt(i)] = delimitersStr.charAt(i);
            }

            end += lastPattern.getLength();
        }

        combineNumber(new BigInteger("10"), end, BigInteger.ZERO, input);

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