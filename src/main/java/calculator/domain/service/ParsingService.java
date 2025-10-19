package calculator.domain.service;

import calculator.domain.entity.ParsedHeader;
import calculator.domain.entity.Tokens;
import calculator.global.config.Delimiter;
import calculator.global.util.RegexUtil;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class ParsingService {
    /**
     * 헤더 파싱: //{custom}\n{numbers} - // 로 시작하지 않으면 기본 모드 (custom = null, numbers = input) - // 로 시작했으나 \n이 없으면: custom만
     * 존재, numbers는 "" 로 반환 (ValidationService에서 "헤더만 있고 numbers 없음" 예외 처리) - CRLF 대응: custom 끝의 \r 제거
     */
    public ParsedHeader parseHeader(String input) {
        if (!input.startsWith("//")) {
            return new ParsedHeader(null, input);
        }

        int nl = input.indexOf('\n');
        if (nl >= 0) {
            String rawCustom = input.substring(2, nl);
            String numbers = input.substring(nl + 1);
            String custom = unescapeCustom(stripTrailingCarriageReturn(rawCustom));
            return new ParsedHeader(custom, numbers);
        }

        int lit = input.indexOf("\\n");
        if (lit >= 0) {
            String rawCustom = input.substring(2, lit);
            String numbers = input.substring(lit + 2); // "\n" 길이 2
            String custom = unescapeCustom(stripTrailingCarriageReturn(rawCustom));
            return new ParsedHeader(custom, numbers);
        }

        String rawCustom = input.substring(2);
        String custom = unescapeCustom(stripTrailingCarriageReturn(rawCustom));
        return new ParsedHeader(custom, "");
    }

    /**
     * 정확 일치 분리: (?:DELIM1|DELIM2|...) 로만 split. 구분자 양옆 공백은 허용하지 않음.
     *
     */
    public Tokens splitNumbers(ParsedHeader header) {
        String alternation = buildDelimiterAlternation(header.custom());
        Pattern splitter = Pattern.compile("(?:" + alternation + ")");
        String numbers = header.numbers();
        String[] arr = numbers.isEmpty() ? new String[0] : splitter.split(numbers, -1);
        return Tokens.of(Arrays.asList(arr));
    }

    private String stripTrailingCarriageReturn(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        int last = s.length() - 1;
        return (s.charAt(last) == '\r') ? s.substring(0, last) : s;
    }

    private String buildDelimiterAlternation(String custom) {
        List<String> base = Delimiter.symbols();
        String baseAlt = String.join("|",
                base.stream().map(RegexUtil::quote).toList()
        );
        if (custom == null || custom.isEmpty()) {
            return baseAlt;
        }
        String quotedCustom = RegexUtil.quote(custom); // 공백 포함 커스텀 허용
        return baseAlt + "|" + quotedCustom;
    }

    private String unescapeCustom(String s) {
        if (s == null || s.isEmpty()) {
            return s;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\\' && i + 1 < s.length()) {
                char n = s.charAt(i + 1);
                if (n == 'n') {
                    sb.append('\n');
                    i++;
                    continue;
                }
                if (n == 't') {
                    sb.append('\t');
                    i++;
                    continue;
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
