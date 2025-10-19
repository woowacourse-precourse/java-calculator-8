package calculator.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberParser {
//    입력 형식 검증 메서드
//    구분자 판단 및 분리
//    문자열을 숫자로 변환
//    이 세가지 메서드로 분리가 필요

    public List<Integer> parse(String input) {
//        빈문자열이 입력되면 0을 반환
        if (input.isEmpty()) {
            return List.of(0);
        }

        boolean startsWithDigit = Character.isDigit(input.charAt(0));
        boolean startsWithCustom = input.startsWith("//");

        if (!(startsWithDigit || startsWithCustom)) {
            throw new IllegalArgumentException("잘못된 값: 숫자 또는 // 로 시작해야 합니다.");
        }

        if (startsWithCustom) {
            return parseCustom(input);
        }

//        기본 구분자로 숫자 구분
        return parseDefault(input);
    }

//    기본 구분자로 구분
    private List<Integer> parseDefault(String input) {
        if (!input.matches("[0-9,:]+")) {
            throw new IllegalArgumentException("잘못된 값: 기본 구분자(, :) 외의 문자가 포함됨");
        }
        String[] tokens = input.split("[,:]");
        return convertTokensToNumbers(tokens);
    }

//    커스텀 구분자로 구분
    private List<Integer> parseCustom(String input) {
//        테스트 코드에서 "//;\\n1"으로 입력 문자열이 들어올 때, 오류 발생
        input = input.replace("\\n", "\n");

        Pattern pattern = Pattern.compile("//(.)\n(.*)");
        Matcher matcher = pattern.matcher(input);
        if (!matcher.matches()) {
            throw new IllegalArgumentException("잘못된 커스텀 형식");
        }

        String delimiter = matcher.group(1);
        String numbersPart = matcher.group(2);
        validateCustomNumbers(numbersPart, delimiter);

        String combinedDelimiter = "[,:" + Pattern.quote(delimiter) + "]";
        String[] tokens = numbersPart.split(combinedDelimiter);
        return convertTokensToNumbers(tokens);
    }

//    커스텀 구분자 외의 문자 포함되어있는지 확인
    private void validateCustomNumbers(String numbersPart, String delimiter) {
//        Pattern.quote()을 사용하는 이유와 기능, 정규표현식에서 특수문자를 안전하게 그대로 취급하기 위해 사용
//        delimiter의 값이 정규표현식에서 특수한 의미를 가진 문자일 가능성 때문에 사용
        String allowed = "^[0-9,:" + Pattern.quote(delimiter) + "]+$";
        if (!numbersPart.matches(allowed)) {
            throw new IllegalArgumentException("잘못된 값: 커스텀 구분자 외의 문자가 포함됨");
        }
    }

//    구분자로 구분된 숫자들을 정수형으로 변환
    private List<Integer> convertTokensToNumbers(String[] tokens) {
        List<Integer> numbers = new ArrayList<>();
        for (String token : tokens) {
            if (token.isEmpty()) {
                numbers.add(0);
                continue;
            }
            try {
                numbers.add(Integer.parseInt(token.trim()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함됨: " + token);
            }
        }
        return numbers;
    }
}
