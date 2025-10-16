package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Calculator {
    private String inputString;
    private final List<String> separatorList;

    public Calculator(String inputString){
        Separator separator = new Separator();

        this.inputString = inputString;
        this.separatorList = separator.getSeparator(inputString);
    }


    public int sum(){
        int result = 0;

        // 커스텀 구분자가 존재하는지 확인
        if (separatorList.size()>2) {
            inputString = inputString.substring(5);
        }

        // 빈 문자열 체크
        if(inputString.isBlank()){
            return result;
        }

        String[] parts = tokenize(inputString);
        List<Integer> numbers = toNumbers(parts);

        for (Integer number : numbers) {
            result += number;
        }
        return result;
    }

    private String[] tokenize(String inputString) {
        String tempInput = inputString;
        String baseSeparator = ",";

        // List를 순회하며 모든 구분자를 하나의 기준 구분자(쉼표)로 치환
        for (String separator : separatorList) {
            if (!separator.equals(baseSeparator)) {
                tempInput = tempInput.replace(separator, baseSeparator);
            }
        }

        // 통일된 기준 구분자(쉼표)로 최종 분리
        String[] parts = tempInput.split(baseSeparator);

        if(parts.length == 0){
            throw new IllegalArgumentException("올바르지 않은 입력입니다: 구분자 외 양수가 입력되지 않았습니다.");
        }
        return parts;
    }

    private List<Integer> toNumbers(String[] parts) {
        List<Integer> numbers = new ArrayList<>();

        for (String part : parts) {
            try{
                int number = Integer.parseInt(part);

                if (number < 0) {
                    throw new IllegalArgumentException("올바르지 않은 입력입니다: 음수는 입력할 수 없습니다.");
                }

                numbers.add(number);
            }catch (NumberFormatException e){
                // 빈 문자열이거나 숫자가 아닌 경우
                throw new IllegalArgumentException("올바르지 않은 입력입니다: 숫자가 아닌 문자열이 포함되었습니다.");
            }
        }
        return numbers;
    }
}
