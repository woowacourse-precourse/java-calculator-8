package calculator;

import java.util.Arrays;

public class Mapper {
    private static final Mapper INSTANCE = new Mapper();

    public int[] map(String[] texts) {
        return Arrays.stream(texts)
                .mapToInt(text -> {
                    final int i;
                    try {
                        i = Integer.parseInt(text);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("입력은 정수 형태여야 합니다. 입력: " + text);
                    }

                    if (i <= 0) {
                        throw new IllegalArgumentException("입력은 반드시 양수여야 합니다. 입력: " + i);
                    }
                    return i;
                })
                .toArray();
    }

    public static Mapper getInstance() {
        return INSTANCE;
    }

    private Mapper() {

    }
}
