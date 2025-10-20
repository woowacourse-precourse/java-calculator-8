package calculator.domain;

import java.util.*;

public class Parser {
    String input;
    Set<String> requirement;

    public Parser(String input) {
        this.input = input;

        // 기본 구분자 조건
        requirement = new HashSet<>();
        requirement.add(",");
        requirement.add(":");
    }

    public List<String> parseInput() throws IllegalArgumentException{
        List<String> result = new ArrayList<>();
        StringBuilder buffer = new StringBuilder();

        // 빈 입력인 경우
        if (input.isBlank()) {
            return result;
        }

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            // 숫자인 경우 -> buffer에 붙이기
            if (Character.isDigit(c)) {
                buffer.append(c);
                continue;
            }

            // 구분자인 경우
            if (requirement.contains(String.valueOf(c))) {
                // 구분자가 연속되는 경우
                if (buffer.isEmpty()) {
                    throw new IllegalArgumentException();
                }

                result.add(buffer.toString());
                buffer.setLength(0);
                continue;
            }

            // 둘 다 아닌 경우
            throw new IllegalArgumentException();
        }

        // 마지막이 숫자 -> 숫자 추가
        if (!buffer.isEmpty()) {
            result.add(buffer.toString());
        }

        // 마지막이 구분자 -> IllegalArgumentException
        else {
            throw new IllegalArgumentException();
        }

        return result;
    }
}
