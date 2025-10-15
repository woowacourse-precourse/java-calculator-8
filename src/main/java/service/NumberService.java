package service;

import Validation.NumberValidation;
import java.util.ArrayList;
import java.util.List;

public class NumberService {
    private final NumberValidation numberValidation = new NumberValidation();

    public List<Integer> getNumbers(String sentence, List<Character> separators) {
        List<Integer> numbers = new ArrayList<>();
        int pivot = 0;

        // 숫자 입력이 시작되는 인덱스 저장
        for (int i = 1; i < sentence.length(); i++) {
            if (sentence.charAt(i - 1) == '\\' && sentence.charAt(i) == 'n') {
                pivot = i + 1;
                break;
            }
        }

        // 입력 숫자 추출
        for (int i = pivot; i < sentence.length(); i++) {
            if (separators.contains(sentence.charAt(i))) {
                numbers.add(Integer.parseInt(sentence.substring(pivot, i)));
                pivot = i + 1;
            }
        }
        numbers.add(Integer.parseInt(sentence.substring(pivot)));

        numberValidation.isAllPositive(numbers);
        return numbers;
    }

    public Integer getSum(List<Integer> numbers) {
        int sum = 0;
        for (Integer number : numbers) {
            sum += number;
        }
        return sum;
    }
}
