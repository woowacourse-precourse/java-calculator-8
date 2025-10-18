package calculator.service;

import calculator.domain.Calculator;
import calculator.exception.ErrorMessage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CalculatorService {
    Calculator calculator=Calculator.buildCalculator();

    public Integer useCalculate(String inputMessage){
        List<String> numberList=Arrays.asList(calculator.splitNumber(inputMessage));
        try{
            repeatTotalUpdate(numberList);
        }catch(NumberFormatException e){
            throw new IllegalArgumentException(ErrorMessage.NOT_NUMBER_ERROR.getMessage());
        }
        return calculator.getTotal();
    }

    public void splitCustomDelimeter(String inputMessage){
        //사용자 지정 구분자 등록
        for (int i=0;i<inputMessage.length();i+=5){
            findCustomDelimeter(inputMessage.substring(i,i+5));
        }
    }

    // 사용자 지정 구분자 호출 (구분자는 한글자 문자로 제한)
    public void findCustomDelimeter(String delimeterMessage){
        //  //\n안에 있는 문자로 updateDelimeter 호출
        Pattern pattern=Pattern.compile("//(.)\\\\n");
        Matcher matcher=pattern.matcher(delimeterMessage);
        if (!matcher.find()){
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_FORMAT.getMessage());
        }
        String customDelimeter=matcher.group(1);
        calculator.updateDelimeter(customDelimeter);
    }

    // 숫자 총합 갱신 요청
    public void repeatTotalUpdate(List<String> numberList) {
        for (String num : numberList) {
            calculator.updateTotal(Integer.parseInt(num));
        }
    }


}
