package calculator;

final class NumberTokens {
    private final String[] tokens;

    NumberTokens(String[] tokens) {
        this.tokens = tokens;
    }

    int sum() {
        int total = 0;
        for (String token : tokens) {
            if (token == null || token.isEmpty()) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
            total += parsePositiveInt(token);
        }
        return total;
    }

    private static int parsePositiveInt(String token) {
        String normalized = token.trim();
        if (normalized.isEmpty()) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
        try {
            int value = Integer.parseInt(normalized);
            if (value < 0) {
                throw new IllegalArgumentException("잘못된 입력입니다.");
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
    }
}
