package calculator;

import java.util.HashSet;
import java.util.Set;

public class SeparatorRepository {
    private final Set<String> separators;

    SeparatorRepository() {
        separators = new HashSet<>();
        separators.add(",");
        separators.add(";");
    }

    public boolean checkingSeparator(String separator) {
        return separators.contains(separator);
    }

}
