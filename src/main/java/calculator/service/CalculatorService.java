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
            for (String num:numberList){
                calculator.updateTotal(Integer.parseInt(num));
            }
        }catch(NumberFormatException e){
            throw new IllegalArgumentException(ErrorMessage.NOT_NUMBER_ERROR.getMessage());
        }
        return calculator.getTotal();

    }
    


}
