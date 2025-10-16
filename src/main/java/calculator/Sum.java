package calculator;

public class Sum {
    private final Long value;

    public Sum(Long value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "결과 : " + value;
    }
}
