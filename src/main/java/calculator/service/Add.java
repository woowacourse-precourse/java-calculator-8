package calculator.service;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class Add {
    private static final Pattern DEFAULT = Pattern.compile("[,:]");
    public int add(String input) {
        if (input == null) {
            return 0;
        }
        String s = input.trim();
        if (s.isEmpty()) {
            return 0;
        }
        List<String> tokens = splitByDefault(s); //
        return 0; //
    }
    private List<String> splitByDefault(String s) {
        String[] parts = DEFAULT.split(s, -1);
        for(String st : parts){
            System.out.println(st);
        }
        return Arrays.asList(parts);
    }
}


