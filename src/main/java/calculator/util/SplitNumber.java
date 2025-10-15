package calculator.util;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class SplitNumber {
    private static final String CHECK_CUSTOM_DELIMITER = "//(.*)\\\\n(.*)";
    public static List<Integer> customDelimiter(String input){
        //커스텀 조건 충족 여부
        //validateNumbers
        return new ArrayList<>(0);
    }
    public static List<Integer> basicDelimiter(String input){
        return new ArrayList<>(0);
    }
    private boolean validateNumbers(List<Integer> nums){
        //양수, 자연수인지
        for(int num:nums){
            if (num < 0){
                return false;
            }
        }
        return true;
    }
}
