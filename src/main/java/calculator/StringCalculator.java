package calculator;

import java.util.*;

public class StringCalculator {

    /*
    * 전체 함수를 통합하여 계산을 시행하는 함수
    * 책임 : 입력한 문자열에서 숫자를 추출하여 더한다.
    * */
    public int calculate(String input){
        if(input.isBlank()){
            return 0;
        }
        List<String> splitInputs = new ArrayList<>(List.of(input));

        splitInputs = getSplitNumbers(splitInputs, ":");
        splitInputs = getSplitNumbers(splitInputs, ",");

        List<Integer> splitIntegerNumbers = getSplitIntegerNumbers(splitInputs);
        checkNegativeNumbers(splitIntegerNumbers);

        int result = addNumbers(splitIntegerNumbers);
        return result;
    }

    /* 결과값(List 형태의 숫자배열)을 합산하는 함수*/
    public int addNumbers(List<Integer> numbers){
        return numbers.stream().reduce(0, (a,b)-> a+b);
    }

    /*
    * List형태의 문자배열을 숫자배열로 형변환하는 함수
    * 책임 : 문자열 배열을 숫자열 배열로 변환한다.
    * 변환시 잘못된 형식일시 IllegalArgumentException 반환
    * */
    public List<Integer> getSplitIntegerNumbers(List<String> inputs){
        List<Integer> integerNumbers = new ArrayList<>();
        for(String input:inputs){
            try{
                int i = Integer.parseInt(input);
                integerNumbers.add(i);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("구분자 형식이 잘못되었습니다.");
            }
        }
        return integerNumbers;
    }

    /*
    * 문자열 배열의 내용을 구분문자열을 바탕으로 구분하는 함수
    * */
    public List<String> getSplitNumbers(List<String> inputs, String delimiter){
        List<String> splitNumbers = new ArrayList<>();
        for(String num:inputs){
            String[] split = num.split(delimiter);
            splitNumbers.addAll(Arrays.asList(split));
        }
        return splitNumbers;
    }

    /*
    * 음수값이 입력되었는지 확인하는 함수
    * 해당함수가 없다면 음수값처리 가능
    * */
    public void checkNegativeNumbers(List<Integer> inputs){
        for(Integer num:inputs){
            if(num < 0){
                throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
            }
        }
    }
}
