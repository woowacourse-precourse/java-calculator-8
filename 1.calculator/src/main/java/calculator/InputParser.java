package calculator;

import java.util.ArrayList;
import java.util.List;

public class InputParser {

    public static List<Integer> parseNumbers(String input) {

        String[] tokens = input.split("[,:]");

        List<Integer> numbers = new ArrayList<>();

        for (String token : tokens) {
            token = token.trim();
            int number = Integer.parseInt(token);
            numbers.add(number);
        }
        
        return numbers;
    }
}
