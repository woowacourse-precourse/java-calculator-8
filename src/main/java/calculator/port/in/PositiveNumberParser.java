package calculator.port.in;

import java.util.List;

public class PositiveNumberParser extends Parser {
    public List<Long> parseLongs(String readLine){
        List<Long> numbers = super.parseLongs(readLine);
        if(numbers.size()==1&&numbers.getFirst()==0)
            return numbers;

        boolean hasNotPositiveNumber = numbers.stream()
                .anyMatch(number -> number <= 0);
        if (hasNotPositiveNumber) {
            throw new IllegalArgumentException("0이하인 정수가 포함되어 있습니다.");
        }
        return numbers;
    }
}
