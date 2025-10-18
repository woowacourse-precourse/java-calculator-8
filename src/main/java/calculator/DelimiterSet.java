package calculator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class DelimiterSet {
    private final List<String> list = new ArrayList<>(List.of(",", ":"));

    public void add(String d) {
        if (d == null || d.isEmpty()) {
            throw new IllegalArgumentException("구분자가 비어 있습니다.");
        }
        // “숫자로만 구성” 금지 (혼합은 허용)
        boolean allDigits = d.chars().allMatch(Character::isDigit);
        if (allDigits) {
            throw new IllegalArgumentException("숫자는 구분자로 사용할 수 없습니다: " + d);
        }
        list.add(d);
    }

    // 멀티문자 구분자 우선 매칭을 위해 길이 내림차순 반환
    public List<String> byLengthDesc() {
        return list.stream()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .toList();
    }
}
