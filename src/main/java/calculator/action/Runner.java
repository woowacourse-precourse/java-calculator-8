package calculator.action;

import calculator.convertor.NumberParser;
import calculator.io.ConsoleInput;
import calculator.io.ConsoleOutput;
import java.math.BigInteger;

public class Runner {
    private ConsoleInput in;
    private ConsoleOutput out;
    private NumberParser np;
    private Calculator cl;

    public Runner(ConsoleInput in,ConsoleOutput output){
        this.in = in;
        this.out = output;
        this.np = new NumberParser(out);
        this.cl = new Calculator();
    }

    public void run(){
        String s = this.in.readLine();

        if(s.isEmpty()){
            throw new IllegalArgumentException("값이 입력되지 않았습니다.");
        }
        else{
            BigInteger[] numbers = this.np.parser(s);
            String ans = this.cl.cal(numbers);
            this.out.println(ans);
        }
    }
}
