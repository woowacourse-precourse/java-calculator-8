package calculator.converter;

import java.util.ArrayList;
import java.util.List;

public class IntegerConverter {

    public List<Integer> getNumbers(String[] parsed) {
        List<Integer> numbers = new ArrayList<>();
        for (String string : parsed) {
            int number = convert(string);
            numbers.add(number);
        }
        return numbers;
    }

    public int convert(String string) {
        try {
            int number = Integer.parseInt(string);
            isNegative(number);
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닌 문자가 입력되었습니다 = " + string);
        }
    }

    private void isNegative(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("[ERROR] 음수는 계산할 수 없습니다.");
        }
    }
}
