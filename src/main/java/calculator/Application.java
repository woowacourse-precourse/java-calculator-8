package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String text = Console.readLine();
        String[] stringNumbers;

        if (text.startsWith("//") && text.contains("\\n")) {
            int index = text.indexOf("\\n");
            String seperators = text.substring(2, index);
            text = text.substring(index+2);
            stringNumbers = text.split("[,:"+ Pattern.quote(seperators) +"]");
        } else {
            stringNumbers = text.split("[,:]");
        } //else 쓰지말기
        List<Integer> intNumbers = parseNumbers(stringNumbers);
        System.out.println("결과 : " + plusNum(intNumbers));
    }

    static List<Integer> parseNumbers(String[] stringNumbers){
        List<Integer> intNumbers = new ArrayList<>();
        for(String s: stringNumbers){
            try {
                int num = Integer.parseInt(s);
                if (num<0){
                    throw new IllegalArgumentException("음수가 있습니다.");
                }
                intNumbers.add(num);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닙니다.");
            }
        }
        return intNumbers;
    }
    
    static int plusNum(List<Integer> intNumbers){
        int sum = 0;
        for(int num: intNumbers){
            sum += num;
        }
        return sum;
    }
}