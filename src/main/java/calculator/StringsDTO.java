package calculator;

public class StringsDTO {
    private String[] strings;

    public StringsDTO(String[] strings) {
        this.strings = strings;

        try {
            checkValid();
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("구분자를 제외한 문자가 입력되었습니다.");
        }
    }

    private void checkValid() {
        if (strings == null) {
            return;
        }

        for (String element : strings) {
            int checkValue = Integer.parseInt(element);
            checkNegative(checkValue);
        }
    }

    private void checkNegative(int checkValue) {
        if (checkValue < 0) {
            throw new IllegalArgumentException("음수가 입력되었습니다.");
        }
        if (checkValue == 0) {
            throw new IllegalArgumentException("0을 입력하였습니다.");
        }
    }

    public String[] getStrings() {
        return strings;
    }
}
