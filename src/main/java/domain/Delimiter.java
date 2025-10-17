package domain;

public class Delimiter {

    private String value;

    public Delimiter(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
    public void updateValue(String value) {
        this.value = value;
    }
}
