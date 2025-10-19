package calculator.Valid;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DelimiterFormatValid {

    public boolean checkCustomDelimiterFormat(String delimiterFormat) {

        if (delimiterFormat.startsWith("//") && !delimiterFormat.contains("\\n")) {
            throw new IllegalArgumentException("커스텀 구분자를 지정하는 형식을 지켜주세요 (형식) // + 구분자 + \\n");
        }

        boolean isCustomDelimiterFormat = delimiterFormat.startsWith("//") && delimiterFormat.contains("\\n");

        if (isCustomDelimiterFormat) {
            checkCustomDelimiterNumber(delimiterFormat);
        }

        return true;
    }

    private void checkCustomDelimiterNumber(String delimiterFormat) {
        String splitData = getCustomDelimiterFormat(delimiterFormat);
        Pattern compile = Pattern.compile("[0-9]");

        if (compile.matcher(splitData).find()) {
            throw new IllegalArgumentException("구분자에는 숫자가 들어갈수 없습니다.");
        }
    }

    private String getCustomDelimiterFormat(String data) {
        String[] split = data.split(Pattern.quote("\\n"));
        return split[0];
    }
}
