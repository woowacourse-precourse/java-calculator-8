package calculator;

import java.util.ArrayList;
import java.util.List;

public class SeparatorProcessor {

    private final List<Separator> preSeparators;

    public SeparatorProcessor() {
        this.preSeparators = List.of(new Separator(","),
                new Separator(":"));
    }

    public List<Separator> makeSeparator(String words) {
        List<Separator> separators = new ArrayList<>(preSeparators);

        if (words.startsWith("//")) {
            int newlineIndex = words.indexOf("\\n");
            if (newlineIndex == -1) {
                throw new IllegalArgumentException("잘못된 입력입니다");
            }
            String custom = words.substring(2, newlineIndex);
            separators.add(new Separator(custom));
        }
        return separators;
    }
}