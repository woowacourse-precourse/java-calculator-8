package calculator;

import java.util.HashSet;
import java.util.Set;

public class SeparatorRepository {
    private final Set<String> separators;

    SeparatorRepository() {
        this.separators = new HashSet<>();
        this.separators.add(",");
        this.separators.add(":");
    }

    public boolean checkingSeparator(String separator) {
        return separators.contains(separator);
    }

    public void setSeparators(String separator) {
        this.separators.add(separator);
    }

}
