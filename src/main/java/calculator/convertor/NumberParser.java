package calculator.convertor;

import calculator.io.ConsoleOutput;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NumberParser {
    private BigInteger[] bigintNumbers;
    private Set<String> Delims;
    private ConsoleOutput Output;
    private CustomCommand Cm;
    private List<String> numberList;

    public NumberParser(ConsoleOutput output){
        this.Output = output;
        this.Delims= new HashSet<>(Set.of(",",":"));
        this.Cm = new CustomCommand();


    }
    
    private List<String> splitByDelims(String input, Set<String> delims) {
        String regex = String.join("|", delims);
        String[] parts = input.split(regex);
        List<String> tokens = new ArrayList<>();

        for (String p : parts) {
            tokens.add(p.trim());
        }

        return tokens;
    }

    public BigInteger[] parser(String line){
        if(line.startsWith("//")){
            String cmd = this.Cm.findCommand(line);
            Delims.add(cmd);
            String lastString = line.substring(4+cmd.length());
            numberList = this.splitByDelims(lastString,Delims);
        }
        else{
            numberList = this.splitByDelims(line,Delims);
        }

        if (numberList.size() == 1) {
            String only = numberList.get(0).trim();
            if (!only.matches("-?\\d+")) {
                throw new IllegalArgumentException("구분자에 의해 분리되지 않았습니다: " + line);
            }
            return new BigInteger[]{ new BigInteger(only) };
        }


        this.bigintNumbers = new BigInteger[numberList.size()];
        for(int i = 0; i< numberList.size(); i++){
            bigintNumbers[i] = new BigInteger(numberList.get(i));
        }
        return this.bigintNumbers;

    }

}
