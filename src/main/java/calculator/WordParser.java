package calculator;

import java.util.Arrays;
import java.util.List;
import java.util.StringJoiner;

public class WordParser {

    private final List<Separator> separators;

    public WordParser(List<Separator> separators) {
        this.separators = separators;
    }

    public List<Integer> parserBySeparators(String input) {
        int separatorIndex = input.indexOf("\\n");
        if(separatorIndex!=-1){
            input=input.substring(separatorIndex+2);
        }
        String regex = makeSeparatorRegex();
        return Arrays.stream(input.split(regex))
                .map(Integer::valueOf)
                .toList();
    }

    public String makeSeparatorRegex() {
        StringJoiner stringJoiner = new StringJoiner("|");
        separators.forEach(separator -> stringJoiner.add(separator.getKeyword()));
        return stringJoiner.toString();
    }
}