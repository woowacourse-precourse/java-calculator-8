package calculator.common;

import java.util.HashSet;
import java.util.Set;

// 구분자 집합을 관리하는 클래스
public class DelimiterSet {
    private final Set<String> delimiters;
    
    public DelimiterSet(Set<String> customDelimiters) {
        this.delimiters = new HashSet<>();
        // 기본 구분자 추가
        this.delimiters.add(",");
        this.delimiters.add(":");
        // 커스텀 구분자 추가
        if (customDelimiters != null) {
            this.delimiters.addAll(customDelimiters);
        }
    }

    public Set<String> getDelimiters() {
        return new HashSet<>(delimiters);
    }
}

