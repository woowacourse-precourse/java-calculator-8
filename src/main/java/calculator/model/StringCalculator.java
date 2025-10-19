package calculator.model;

import java.util.ArrayList;
import java.util.List;

// 핵심 로직 클래스.
public class StringCalculator {
    private final DelimiterExtracter extracter = new DelimiterExtracter();
    private String input = "";

    public StringCalculator(String input) {
        this.input = input;
    }

    public int calculate(){
        String[] strArr;

        if (input != null && !input.isBlank()){
//            System.out.println("input is not empty.");

            if (extracter.hasCustomDelimiter(input)){
                String customDelimiter = "";

                customDelimiter = extracter.getCustomDelimiter(input);
                System.out.println(customDelimiter);

                input = extracter.stripCustomDelimiterHeader(input);
                System.out.println(input);

                strArr = extracter.splitByDelimiters(input);
                for (String s : strArr){
                    System.out.println(s);
                }
            } else {
                System.out.println("there isn't any custom delimiter");
            }
        } else {
            System.out.println("input is empty");
        }

        return 0;
    }
}