package calculator.strategy;

public class DefaultDelimiterStrategy implements DelimiterStrategy {


    @Override
    public String[] split(String input) {
        return input.split("[,:]");
    }
}
