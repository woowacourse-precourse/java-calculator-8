package calculator.service;

import java.util.List;

public class Add {
    public int add(String input) {
        if (input == null) {
            return 0;
        }
        String s = input.trim();
        if (s.isEmpty()) {
            return 0;
        }
        List<String> tokens = List.of(s); //
        return 0; //
    }
}

