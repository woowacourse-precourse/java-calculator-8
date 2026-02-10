package calculator;

final class DelimiterSet{
    private final Character custom;

    DelimiterSet(Character custom) {
        this.custom = custom;
    }

    String buildSplitRegex() {
        if (custom == null) {
            return "[,:]";
        }
        return "[,:" + escapeInClass(custom) + "]";
    }

    private static String escapeInClass(char ch) {
        switch (ch) {
            case '\\':
            case '^':
            case '-':
            case ']':
                return "\\" + ch;
            default:
                return String.valueOf(ch);
        }
    }
}


