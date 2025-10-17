package calculator.action;

import java.math.BigInteger;

public class Calculator {
    private BigInteger sum;
    public Calculator(){
        this.sum = new BigInteger("0");
    }

    public String cal(BigInteger[] numbers){
        for(BigInteger n : numbers){
            sum = sum.add(n);
        }
        return sum.toString();
    }


}
