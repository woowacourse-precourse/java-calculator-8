package calculator.domain;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class CustomParser implements Parser {

    private static final String FIRST_DELIMITER_WORD = "//";
    private static final String LAST_DELIMITER_WORD = "\n";

    @Override
    public List<Integer> parse(String input) {
        input = input.replace("\\n", "\n");

        if(!(input.startsWith(FIRST_DELIMITER_WORD) && input.contains(LAST_DELIMITER_WORD))){
            throw new IllegalArgumentException("올바른 커스텀 구분자 형식이 아닙니다.");
        }
        String delimiter = findDelimiter(input);

        String parseStr = findNumbersPart(input);
        
        // 빈 문자열이면 빈 리스트 반환 (0을 반환하기 위해)
        if(parseStr.trim().isEmpty()) {
            return Arrays.asList();
        }
        
        String[] parseInput = parseStr.split(Pattern.quote(delimiter));

        try {
            return Arrays.stream(parseInput)
                    .map(String::trim)
                    .map(Integer::parseInt)
                    .collect(Collectors.toList());
        }catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자로 변환할 수 없는 값이 포함되어 있습니다.", e);
        }
    }

    private String findDelimiter(String input){
        int index = input.indexOf(LAST_DELIMITER_WORD); // 줄바꿈("\n") 위치 찾기
        return input.substring(FIRST_DELIMITER_WORD.length(),index); // "//" 다음부터 "\n" 앞까지 잘라서 구분자로 사용
    }

    private String findNumbersPart(String input) {
        int index = input.indexOf(LAST_DELIMITER_WORD);
        return input.substring(index+LAST_DELIMITER_WORD.length());
    }
}
