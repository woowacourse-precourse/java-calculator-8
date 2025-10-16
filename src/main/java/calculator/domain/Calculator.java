package calculator.domain;

import java.util.List;

public class Calculator {
    private final Parser parser;

    public Calculator(Parser parser) { // 입력에 맞는 파서를 주입받음
        this.parser = parser;
    }

    public int calculate(String input){
        if(input == null || input.trim().isEmpty()){
            return 0;
        }

        List<Integer> parseNumbers = parser.parse(input);

        validate(parseNumbers);

        return parseNumbers.stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    private void validate(List<Integer> parseNumbers){
        for(int num : parseNumbers){
            if(num<0){
                throw new IllegalArgumentException("음수는 계산할 수 없습니다.");
            }
        }
    }

}
