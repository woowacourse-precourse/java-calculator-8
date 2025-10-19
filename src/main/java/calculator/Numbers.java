package calculator;

import java.util.ArrayList;
import java.util.List;

public class Numbers {
    // 숫자들의 목록을 안전하게 보관함.
    private final List<Integer> numbers;

    // 생성자에서 숫자 조각(String[])을 받아서 진짜 숫자 리스트로 변환하고 검증함.
    public Numbers(String[] numberStrings) {
        this.numbers = convertAndValidate(numberStrings);
    }

    private List<Integer> convertAndValidate(String[] numberStrings) {
        List<Integer> convertedNumbers = new ArrayList<>();
        for (String number : numberStrings) {
            String trimmedNumber = number.trim();
            // 문자열 비어있나 확인.
            if (trimmedNumber.isEmpty()) {
                continue;
            }

            int parsedNumber;
            try {
                // 먼저 숫자로 변환
                parsedNumber = Integer.parseInt(trimmedNumber);
            } catch (NumberFormatException e) {
                // 숫자가 아닌 경우 요구사항에 맞는 예외로 변경하여 발생
                throw new IllegalArgumentException("숫자가 아닌 문자가 포함되어 있습니다.");
            }

            // 음수인지 확인하기
            if (parsedNumber < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
            convertedNumbers.add(parsedNumber);
        }
        return convertedNumbers;
    }

    public int sum() {
        int total = 0;
        for (int number : this.numbers) {
            total += number;
        }
        return total;
    }

}
