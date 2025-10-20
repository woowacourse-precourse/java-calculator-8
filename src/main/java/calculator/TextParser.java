package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class TextParser {
    private String inputText;
    // 기본 구분자(쉼표, 콜론) list
    private final ArrayList<String> delimiters = new ArrayList<>(Arrays.asList(",", ":"));


    public int[] parseNumbers(String inputText) {
        this.inputText = inputText;

        if (this.inputText == null || this.inputText.trim().isEmpty()) {
            return new int[]{0};
        }

        // 커스텀 구분자 추출
        extractCustomDelimiter();

        // 구분자 기준으로 문자열 분리
        String[] splitedInputTexts = splitByDelimiter();

        // 문자열 배열을 정수 배열로 변환
        int[] parsedInts = convertToIntArray(splitedInputTexts);

        return parsedInts;
    }

    private String[] splitByDelimiter() {
        // Split 위한 정규 표현식 -> 구분자들을 '|'로 연결, 각 구분자는 Pattern.quote로 이스케이프 처리
        String re = this.delimiters.stream()
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
        return this.inputText.split(re);
    }

    private void extractCustomDelimiter() {
        // 커스텀 구분자가 없는 경우 종료
        if (!this.inputText.startsWith("//")) {
            return;
        }

        int newLineIndex = this.inputText.indexOf("\\n");

        if (newLineIndex == -1 || newLineIndex != 3) {
            throw new IllegalArgumentException("잘못된 커스텀 구분자 지정 문법입니다.");
        }
        // 커스텀 구분자를 splice하고 입력값의 prefix(구분자 지정) 제거
        String customDelimiter = this.inputText.substring(2, 3);
        this.inputText = this.inputText.substring(5);

        // 커스텀 구분자가 숫자인지 확인
        try {
            Integer.parseInt(customDelimiter);
            throw new IllegalArgumentException("커스텀 구분자로 숫자는 지정할 수 없습니다.");
        } catch (NumberFormatException e) {
            // 정상 케이스
        }

        // 구분자 list에 추가
        this.delimiters.add(customDelimiter);
    }

    private int[] convertToIntArray(String[] strArr) {
        // 문자열 배열을 정수 배열로 변환
        int [] results;
        try {
            results = Arrays.stream(strArr)
                    .mapToInt(Integer::parseInt)
                    .toArray();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("압력 문자열에 숫자, 구분자가 아닌 문자가 포함되어 있습니다.");
        }
        return results;
    }
}
