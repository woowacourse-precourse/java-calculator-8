package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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

        if (!str.startsWith("//")) {
            String[] tokens = str.split("[,;]");

            nums = Arrays.stream(tokens)
                    .filter(token -> !token.trim().isEmpty())
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());

        } else {
            // 커스텀 구분자 처리 로직 (이 부분도 개선 가능)
        }

        System.out.println("결과 : " + sum);
    }
}
