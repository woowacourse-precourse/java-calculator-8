package calculator;

import java.util.HashSet;
import java.util.Set;

public class SeparatorRepository {
    private Set<String> separatos;

    SeparatoRepository() {
        separatos = new HashSet<>();
        separatos.add(",");
        separatos.add(";");
    }


    public boolean checkingSeparator() {
        return separatos;
    }

}
