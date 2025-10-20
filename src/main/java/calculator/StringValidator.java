package calculator;

public class StringValidator {
    public boolean validateNumber(Character character) {
        if (!Character.isDigit(character)) {
            return false;
        }
        return true;
    }

    public boolean validateSeparator(Character character, SeparatorRepository separatorRepository) {
        String sp = character.toString();
        if (!separatorRepository.checkingSeparator(sp)) {
            return false;
        }
        return true;
    }

    public int validateCustom(String formula, int start, SeparatorRepository separatorRepository) {
        StringBuffer sb = new StringBuffer();
        while (start < formula.length()) {
            if (formula.charAt(start) == '\\' && formula.charAt(start + 1) == 'n') {
                separatorRepository.setSeparators(sb.toString());
                sb = new StringBuffer();
                break;
            }
            sb.append(formula.charAt(start));
            start++;
        }
        if (!sb.isEmpty()) {
            throw new IllegalArgumentException();
        }
        return start;
    }
}
