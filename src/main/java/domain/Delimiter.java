package domain;

import java.util.Arrays;
import java.util.regex.Pattern;

public class Delimiter {

    // 정규식 형태로 저장
    private String value;

    public Delimiter(String value) {
        this.value = value.equals("[,:]") ? value : Pattern.quote(value);
    }

    public int[] splitToInts(String numberPart) {
        return Arrays.stream(numberPart.split(value))
                .mapToInt(i -> Integer.parseInt(i))
                .toArray();
    }


    public String extractNumbers(String input) {
        if (input.startsWith("//")) {
            this.value = input.substring(2,3);
            return input.substring(5);
        }
        System.out.println(input);
        return input;
    }

}
