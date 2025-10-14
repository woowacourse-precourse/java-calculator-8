package calculator;

public class StringCalculator implements DigitSum {

    @Override
    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] split = input.split("[,:]");
        int totalSum = 0;
        for (String numStr : split) {
            if (numStr.isEmpty()) {
                continue;
            }

            try {
                int num = Integer.parseInt(numStr);
                if (num < 0) {
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                }
                totalSum += num;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("유효하지 않은 형식입니다.");
            }
        }
        return totalSum;
    }
}
