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

        // 커스텀 구분자 추가
        addRequirement();
    }

    public void addRequirement() {
        if (input.startsWith("//")) {
            input = input.replace("\\n", "\n");

            String[] parts = input.split("\n", 2);

            // \n이 없거나 2개 이상이라 header / body로 나눠지지 않는 경우
            if (parts.length != 2) {
                throw new IllegalArgumentException();
            }

            String header = parts[0];
            String body = parts[1];

            // 커스텀 구분자 값이 올바르지 않은 경우
            // //X가 아닌경우
            if (header.length() != 3) {
                throw new IllegalArgumentException();
            }

            // 구분자 값이 숫자인 경우
            if (Character.isDigit(header.charAt(2))) {
                throw new IllegalArgumentException();
            }

            // 헤더는 requirement 추가
            char customRequirement = header.charAt(2);
            requirement.add(String.valueOf(customRequirement));

            // input은 업데이트
            input = body;
        }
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
