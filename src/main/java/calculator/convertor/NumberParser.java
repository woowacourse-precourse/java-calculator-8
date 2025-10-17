package calculator.convertor;

import calculator.io.ConsoleOutput;
import java.math.BigInteger;

public class NumberParser {
    private BigInteger[] numbers;
    private ConsoleOutput output;
    private CustomCommand cm;
    private String sb;
    private String[] number;
    public NumberParser(ConsoleOutput output){
        this.output = output;
        this.cm = new CustomCommand();
    }

    public BigInteger[] parser(String line){
        if(line.startsWith("//")){
            String cmd = this.cm.findCommand(line);
            this.sb = line.substring(4+cmd.length());
            this.number = sb.split(cmd);
        }
        else{
            this.sb = line;
            this.number = sb.split("[:,]");
        }
        this.numbers = new BigInteger[number.length];
        for(int i =0; i<number.length; i++){
            numbers[i] = new BigInteger(number[i]);
        }
        return this.numbers;

    }

}
