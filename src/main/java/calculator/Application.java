package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        String input = Console.readLine();
        System.out.println(input);
        List<String> defaultDelimiters = Arrays.asList(",", ":");
        List<String> customDelimiters = Util.extractCustomDelimiters(input);

        // 기본 구분자 + 커스텀 구분자 병합 후 중복 제거
        List<String> allDelimiters = new ArrayList<>(new LinkedHashSet<>(defaultDelimiters));
        allDelimiters.addAll(customDelimiters);
        allDelimiters = new ArrayList<>(new LinkedHashSet<>(allDelimiters));
        
        // 숫자 리스트 파싱 및 합산
        List<Integer> numbers = Util.parseNumbers(input, allDelimiters);
        int sum = 0;
        for (Integer n : numbers) {
            sum += n;
        }
        System.out.println("결과 : " + sum);
    }
}
