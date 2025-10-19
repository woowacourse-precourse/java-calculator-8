package calculator.model;

import java.util.ArrayList;
import java.util.List;

// 핵심 로직 클래스.
public class StringCalculator {
    private final DelimiterExtracter extracter = new DelimiterExtracter();

    public int calculate(String input){
        if (input != null && !input.isBlank()){
//            System.out.println("input is not empty.");
            List<String> delimiters = new ArrayList<>(List.of(",", ":"));   // 구분자 리스트.

            if (extracter.hasCustomDelimiter(input)){
                System.out.println("has a custom delimiter");
            } else {
                System.out.println("there isn't any custom delimiter");
            }
        } else {
            System.out.println("input is empty");
        }

        return 0;
    }
}