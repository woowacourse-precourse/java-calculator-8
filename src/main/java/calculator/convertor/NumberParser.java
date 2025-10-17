package calculator.convertor;

import calculator.io.ConsoleInput;
import calculator.io.ConsoleOutput;
import java.math.BigInteger;

public class NumberParser {
    private BigInteger[] numbers;
    private ConsoleOutput output;
    public NumberParser(ConsoleOutput output){
        this.output = output;
    }

    public BigInteger[] parser(String line){
        String[] number = line.split("[:,]");
        this.numbers = new BigInteger[number.length];
        for(int i =0; i<number.length; i++){
            numbers[i] = new BigInteger(number[i]);
        }
        return this.numbers;

    }

}
