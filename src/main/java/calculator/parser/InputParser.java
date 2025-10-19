package calculator.parser;

import java.util.Arrays;
import java.util.List;

public class InputParser {

    public static List<Integer> converToIntegerList(String userInput){
        return Arrays.stream(userInput.trim().split("[,:]"))
                .mapToInt(Integer::parseInt)
                .boxed()
                .toList();
    }
}
