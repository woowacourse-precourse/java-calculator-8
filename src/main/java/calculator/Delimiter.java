package calculator;


import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * 구분자(Delimiter)를 나타내는 클래스
 */
public final class Delimiter {

    /**
     * 기본 구분자 목록( ,와 :)
     */
    private static final List<String> DEFAULT_DELIMITERS = List.of(",", ":");


    private final List<String> delimiterValues;
    private final Pattern splitPattern;


    /**
     * Private 생성자
     * @param delimiterValues 사용자가 정의한 구분자 항목 List
     */
    private Delimiter(List<String> delimiterValues)
    {
        this.delimiterValues = List.copyOf(delimiterValues);
        this.splitPattern = Pattern.compile(buildRegex(this.delimiterValues));
    }

    /**
     * Default Delimiter들만 반환하는 메서드
     * @return Delimiter 객체
     */
    public static Delimiter ofDefault()
    {
        return new Delimiter(DEFAULT_DELIMITERS);
    }

    /**
     * Custom Delimiter와 Default Delimiter들을 모두 포함시켜 반환하는 메서드
     * @param customDelimiter 사용자가 정의한 구분자 항목
     * @return Delimiter 객체
     *
     */
    public static Delimiter withCustom(String customDelimiter)
    {
        if (customDelimiter == null || customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자는 비어 있을 수 없습니다.");
        }
        List<String> delimiters = new ArrayList<>(DEFAULT_DELIMITERS);
        delimiters.add(customDelimiter);
        return new Delimiter(delimiters);
    }

    /**
     * 가지고 있는 Delimiter 들을 이용하여서, 들어온 문자열을 분리하는 메서드
     */
    public String[] split(String expressionInput)
    {
        // 입력 유효성 검증도 같이 진행
        if (expressionInput == null || expressionInput.isBlank())
        {
            // 빈 문자열일 경우, 빈 배열 반환
            return new String[0];
        }

        //
        return splitPattern.split(expressionInput);
    }


    /**
     * 구분자 목록을 OR(`|`)로 결합한 정규표현식 문자열 생성
     * @param delimiters
     * @return
     */
    private static String buildRegex(List<String> delimiters)
    {
        // 각 구분자를 Pattern.quote로 이스케이프 후 OR(`|`)로 결합
        return String.join("|", delimiters.stream().map(Pattern::quote).toList());

    }


}
