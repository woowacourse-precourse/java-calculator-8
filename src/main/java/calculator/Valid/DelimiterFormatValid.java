package calculator.Valid;

import java.util.regex.Pattern;

public class DelimiterFormatValid {

    public boolean checkCustomDelimiterFormat(String delimiterFormat) {

        if (delimiterFormat.startsWith("//") && !delimiterFormat.contains("\\n")){
            throw new IllegalArgumentException("커스텀 구분자를 지정하는 형식을 지켜주세요 (형식) // + 구분자 + \\n");
        }

        return true;
    }

    private String addTestDummeData(String format) {
        return format.concat("1;2;3");
    }
}
