package calculator.parsing.header;

import calculator.common.ParsedHeader;

import java.util.HashSet;
import java.util.Set;

/**
 * 단일 문자 구분자 파싱 정책
 * //x\n 형식, 길이==1 강제
 */
public class SingleCharacterPolicy implements HeaderParsingPolicy {
    private static final String PREFIX = "//";
    private static final String NL = "\\n";
    
    @Override
    public ParsedHeader parse(String input) {
        if (input == null || input.isBlank()) {
            return new ParsedHeader(new HashSet<>(), "");
        }
        
        if (!input.startsWith(PREFIX)) {
            return new ParsedHeader(new HashSet<>(), input);
        }
        
        return parseHeaders(input);
    }
    
    private ParsedHeader parseHeaders(String input) {
        String rest = input;
        Set<String> customDelimiters = new HashSet<>();
        
        while (rest.startsWith(PREFIX)) {
            HeaderInfo headerInfo = extractHeader(rest);
            customDelimiters.add(headerInfo.delimiter);
            rest = headerInfo.remaining;
        }
        
        return new ParsedHeader(customDelimiters, rest);
    }
    
    private HeaderInfo extractHeader(String input) {
        int nlIdx = input.indexOf(NL);
        validateNewlineExists(nlIdx);
        
        String header = input.substring(PREFIX.length(), nlIdx);
        validateSingleCharacter(header);
        
        String remaining = input.substring(nlIdx + NL.length());
        return new HeaderInfo(header, remaining);
    }
    
    private void validateNewlineExists(int nlIdx) {
        if (nlIdx < 0) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류: \\n이 없습니다");
        }
    }
    
    private void validateSingleCharacter(String header) {
        if (header.length() != 1) {
            throw new IllegalArgumentException("단일 문자 구분자만 허용됩니다: " + header);
        }
    }
    
    private static class HeaderInfo {
        final String delimiter;
        final String remaining;
        
        HeaderInfo(String delimiter, String remaining) {
            this.delimiter = delimiter;
            this.remaining = remaining;
        }
    }
}
