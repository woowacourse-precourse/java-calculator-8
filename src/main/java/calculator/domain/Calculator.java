package calculator.domain;

import java.util.regex.Pattern;

public class Calculator {
    private Integer total;
    private String delimeter;

    private Calculator (){
        this.total=0;
        this.delimeter= Pattern.quote(",")+"|"+Pattern.quote(";");
    }

    // static 메소드 팩토리
    public static Calculator buildCalculator(){
        return new Calculator();
    }
    


}
