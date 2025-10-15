package calculator;

import java.util.List;

public class Converter {

    List<Integer> convertStringToInt(List<String> tokens) {
        return tokens.stream().map(Integer::parseInt).toList();
    }
}
