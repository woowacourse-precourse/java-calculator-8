package calculator;

import java.util.HashSet;
import java.util.Set;

public class DelimiterFactory {
    Set<Character> delimiters = new HashSet<>();

    public DelimiterFactory(){
        delimiters.add(',');
        delimiters.add(';');
    }

    public void saveDelimiter(Character delimiter){
        delimiters.add(delimiter);
    }

    public boolean isDelimiter(char suspect) {
        return delimiters.contains(suspect);
    }
}
