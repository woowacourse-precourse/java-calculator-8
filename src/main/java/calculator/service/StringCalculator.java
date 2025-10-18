package calculator.service;

import java.util.stream.Stream;

public class StringCalculator {

    public int sum(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] parts = input.split("[,:]");

        int total = 0;
        for (String p : parts) {
            String token = p.strip();
            if (token.isEmpty()) continue;

            int n = Integer.parseInt(token);
            total += n;
        }
        return total;
    }
}
