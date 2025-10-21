package calculator;


import java.util.List;

public class Mapper {
    private static final Mapper INSTANCE = new Mapper();

    public List<Integer> map(List<String> texts) {
        return texts.stream()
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
                }).boxed().toList();
    }

    public static Mapper getInstance() {
        return INSTANCE;
    }

    private Mapper() {

    }
}
