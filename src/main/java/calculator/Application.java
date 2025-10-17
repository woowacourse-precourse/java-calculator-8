package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class Application {

    public static void main(String[] args) {
        int sum = 0;
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = camp.nextstep.edu.missionutils.Console.readLine();
        if(str.isEmpty()){
            System.out.println(0);
            return;
        }

        List<Integer> nums = new ArrayList<>();
        try {
            if (!str.startsWith("//")) {
                String[] tokens = str.split("[,:]");

                nums = Arrays.stream(tokens)
                        .filter(token -> !token.trim().isEmpty())
                        .map(String::trim)
                        .map(token -> {
                            int n = Integer.parseInt(token);
                            if (n < 1) throw new IllegalArgumentException();
                            return n;
                        })
                        .collect(Collectors.toList());

            } else {
                int newlineIndex = str.indexOf("\n");
                int offsetAfterNewline = 1;

                if (newlineIndex < 0){
                    newlineIndex = str.indexOf("\\n");
                    offsetAfterNewline = 2;
                }

                if (newlineIndex < 0) {
                    throw new IllegalArgumentException();
                }

                String customDelimiter = str.substring(2, newlineIndex);
                String numbersPart = str.substring(newlineIndex + offsetAfterNewline);

                String[] tokens = numbersPart.split(Pattern.quote(customDelimiter));

                nums = Arrays.stream(tokens)
                        .filter(token -> !token.isEmpty())
                        .map(String::trim)
                        .map(token -> {
                            int n = Integer.parseInt(token);
                            if (n < 1) throw new IllegalArgumentException();
                            return n;
                        })
                        .collect(Collectors.toList());
            }
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        for(var n : nums){
            sum += n;
        }

        System.out.println("결과 : " + sum);
    }
}
