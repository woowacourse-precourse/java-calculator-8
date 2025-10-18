package calculator.domain;

import java.util.*;
import java.util.regex.*;

//실제 계산 담당
public class StringAddCalculator {

    public int add(String input) {
        //F01: 빈 입력이면 0 반환
        if (input == null || input.isEmpty()) {
            return 0;
        }


        // F02~F03:구분자 처리
        String[] tokens;
        if(input.startsWith("//")){
            String[] parts = input.split("\n",2);
            String delimiter = parts[0].substring(2);
            String delimiterRegex = java.util.regex.Pattern.quote(delimiter);
            tokens = parts[1].split(delimiterRegex);

        } else{
            String delimiter = ",|:";
            //숫자 split
            tokens = input.split(delimiter);

        }

        return 0;
    }








}
