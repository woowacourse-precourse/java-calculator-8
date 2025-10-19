package calculator.parsing.body;

import calculator.common.Token;
import calculator.common.ParsedHeader;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;


// 정규식을 사용한 스캐닝 정책
public class RegexScanningPolicy implements ScanningPolicy {
    
    @Override
    public Token scan(ParsedHeader parsedHeader) {
        String value = parsedHeader.getBodyValue();
        
        if (value == null || value.trim().isEmpty()) {
            return new Token(new String[0]);
        }
        
        String regex = buildRegex(parsedHeader.getDelimiters());
        String[] values = value.split(regex, -1);
        return new Token(values);
    }
    
    // 긴문자 부터 매칭해야지 짧은 토큰이 긴 토큰에 포함된걸 안자를수 있음 (1,,2,3 => (,, => ,)순으로 파싱결과 "1" "2" "3" but (, =>,,순으로 파싱) "1" "" "2" "3")
    private String buildRegex(Set<String> delimiters) {
        List<String> sorted = new ArrayList<>(delimiters);
        sorted.sort((a, b) -> Integer.compare(b.length(), a.length()));
        List<String> quoted = sorted.stream().map(Pattern::quote).toList();
        return "(?:" + String.join("|", quoted) + ")";
    }
}