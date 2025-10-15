package calculator.domain;

import java.util.List;

public class Number {
    //입력값 유효성 검사 및 숫자 리스트 관리
    private boolean validateNumbers(List<Integer> numbers){
        //양수, 자연수인지
        for(int number : numbers){
            if (number < 0){
                return false;
            }
        }
        return true;
    }
}
