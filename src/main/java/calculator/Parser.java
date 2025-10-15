package calculator;

import java.util.Arrays;
import java.util.List;

public class Parser {

    List<String> splitTokens(String input) {
        return Arrays.asList(input.split("[,:]"));
    }

}