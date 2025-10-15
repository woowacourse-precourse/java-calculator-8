package calculator.parser;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DelimiterParser {
    // 기본 구분자는 불변으로 보관 (전역 오염 방지)
    private static final Set<Character> DEFAULT_DELIMS = Set.of(',', ':');

    /**
     * 기본 구분자(, :)로만 분리
     */
    public List<String> split(String input) {
        if (input == null || input.trim().isEmpty()) {
            return Collections.emptyList();
        }
        return splitByDelims(input, DEFAULT_DELIMS);
    }

    /**
     * 커스텀 헤더가 있으면 기본+커스텀 혼용 허용으로 분리, 없으면 기본만
     */
    public List<String> splitAllowMixing(String input) {
        if (input == null || input.trim().isEmpty()) {
            return Collections.emptyList();
        }

        if (!input.startsWith("//")) {
            return split(input); // 헤더 없음: 기본 구분자만
        }

        // 헤더 끝 위치 찾기: 실제 '\n' 우선, 없으면 리터럴 "\\n" 지원 (콘솔과 테스트 모두에서 \n 을 인식하기 위함)
        int nl = input.indexOf('\n');
        int offset = 1;
        if (nl < 0) {
            nl = input.indexOf("\\n");
            offset = 2;
        }
        if (nl < 0) {
            throw new IllegalArgumentException("커스텀 구분자 헤더 형식이 올바르지 않습니다");
        }

        String header = input.substring(2, nl);
        if (header.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 단일 문자여야 합니다");
        }

        char custom = header.charAt(0);
        String body = input.substring(nl + offset);

        // 기본 + 커스텀 합집합(전역 오염 방지: 지역 Set 사용)
        Set<Character> delims = new HashSet<>(DEFAULT_DELIMS);
        delims.add(custom);

        return splitByDelims(body, delims);
    }

    /**
     * 지정 구분자 집합으로 직접 파싱 (정규식 미사용, 공백/빈 토큰 보존)
     */
    private List<String> splitByDelims(String input, Set<Character> delims) {
        List<String> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (delims.contains(ch)) {
                tokens.add(sb.toString().trim());
                sb.setLength(0);
            } else {
                sb.append(ch);
            }
        }
        tokens.add(sb.toString().trim());
        return tokens;
    }
}
