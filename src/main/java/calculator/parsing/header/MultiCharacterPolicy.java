package calculator.parsing.header;

import calculator.common.ParsedHeader;

import java.util.HashSet;
import java.util.Set;


// 다중 문자 구분자 파싱 정책 "//:,.\n" 형식, 길이≥1 허용
public class MultiCharacterPolicy implements HeaderParsingPolicy {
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
        validateHeaderNotEmpty(header);
        
        String remaining = input.substring(nlIdx + NL.length());
        return new HeaderInfo(header, remaining);
    }
    
    private void validateNewlineExists(int nlIdx) {
        if (nlIdx < 0) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류: \\n이 없습니다");
        }
    }
    
    private void validateHeaderNotEmpty(String header) {
        if (header.isEmpty()) {
            throw new IllegalArgumentException("구분자가 비어있습니다");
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
