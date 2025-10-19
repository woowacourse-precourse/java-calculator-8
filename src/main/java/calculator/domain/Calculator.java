package calculator.domain;

import calculator.exception.Validator;

import java.util.regex.Pattern;

public class Calculator {
    private Integer total;
    private String delimeter;

    private Calculator (){
        this.total=0;
        this.delimeter= Pattern.quote(",")+"|"+Pattern.quote(":");
    }

    // static 메소드 팩토리
    public static Calculator buildCalculator(){
        return new Calculator();
    }

    // 누적 총합 갱신
    public void updateTotal(Integer num){
        Validator.checkPositiveNumber(num);
        total=total+num;
    }

    // 사용자 지정 구분자 추가 (구분자 등록)
    public void updateDelimeter(String customDelimeter){
        delimeter=delimeter+"|"+Pattern.quote(customDelimeter);
    }

    // 총합 반환
    public Integer getTotal(){
        return total;
    }

    // 구분자로 숫자 쪼개기
    public String[] splitNumber(String numberString){
        String[] numberList=numberString.split(delimeter);
        return numberList;
    }


}
