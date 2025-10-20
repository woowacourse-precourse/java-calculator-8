package calculator.service;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Add {
    private static final Pattern DEFAULT = Pattern.compile("[,:]");
    public int add(String input) {
        if (input == null) {
            return 0;
        }
        String s = input.trim();
        if (s.isEmpty()) {
            return 0;
        }
        List<String> tokens = splitByDefault(s);
        List<Integer> nums = toIntegers(tokens);

        return sum(nums); //
    }
    private List<String> splitByDefault(String s) {
        String[] parts = DEFAULT.split(s, -1);
        return Arrays.asList(parts);
    }
    // 상수 변환
    private List<Integer> toIntegers(List<String> tokens) {
        return tokens.stream()
            .map(String::trim)
            .filter(t -> !t.isEmpty())
            .map(Integer::parseInt)
            .toList();
    }
    private int sum(List<Integer> nums) {
        int result = 0;
        for (int n : nums) {
            result += n;
        }
        return result;
    }
}


