package calculator.obj;

import java.util.HashSet;
import java.util.Set;

public class CalculationSupporter {

    private final Set<Character> separators = new HashSet<>(Set.of(',', ':'));

    public boolean isSeparatorIncluded(String str) {
        if (str.length() > 4) {
            String substring = str.substring(0, 5);
            return substring.startsWith("//") && substring.endsWith("\\n");
        }
        return false;
    }

    public void addCustomSeparator(Character customSeparator) {
        this.separators.add(customSeparator);
    }

    public boolean isSeparator(String prevSubstr, char ch) {
        try {
            // 구분자
            if (separators.contains(ch))
                return true;
            // 숫자
            /**
             * 첫 번째 조건 : 현재 구분된 수가 1자리 숫자인 경우 (양수여야 함)
             * 두 번째 조건 : 현재 구분된 수가 2자리 이상의 숫자인 경우
             */
            else if (Integer.parseInt(String.valueOf(ch)) > 0 ||
                    (Integer.parseInt(prevSubstr) > 0 && Integer.parseInt(String.valueOf(ch)) >= 0))
                return false;
        } catch (Exception e) {
            throw new IllegalArgumentException("입력받은 문자열에 올바르지 않은 문자가 포함되어 있습니다.");
        }
        throw new IllegalArgumentException("입력받은 문자열에 올바르지 않은 문자가 포함되어 있습니다.");
    }
}


