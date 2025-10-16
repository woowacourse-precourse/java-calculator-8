package calculator;

public class Sum {
    private final Long value;

    public Sum(Long value) {
        this.value = value;
    }

    public Sum plus(Long num) {
        return new Sum(this.value + num);
    }

    @Override
    public String toString() {
        return "결과 : " + value;
    }
}
