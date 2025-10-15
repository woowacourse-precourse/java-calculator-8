package calculator.domain;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DefaultParser implements Parser {

    private static final String DEFAULT_DELIMITER = "[,:]"; // 쉼표 또는 콜론으로 구분

    @Override
    public List<Integer> parse(String input) {
        String[] parseInput = input.split(DEFAULT_DELIMITER);

        try{
            return Arrays.stream(parseInput)
                    .map(String::trim)
                    .map(Integer::parseInt) // 해당 부분에서 NumberFormatException 발생 가능
                    .collect(Collectors.toList());
        }catch (NumberFormatException e){
            throw new IllegalArgumentException();
        }
    }
}
