package calculator.action;

import java.math.BigInteger;

public class Calculator {
    private BigInteger sum;
    public Calculator(){
        this.sum = new BigInteger("0");
    }

    public String cal(BigInteger[] numbers){
        for(BigInteger n : numbers){
            if(n != n.abs()){
                throw new IllegalArgumentException("음수를 입력 할 수 없습니다");
            }
            sum = sum.add(n);
        }
        return sum.toString();
    }


}
