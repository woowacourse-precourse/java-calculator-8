package calculator;

import java.util.ArrayList;
import java.util.Arrays;

public class TextParser {
    private String inputText;
    // 기본 구분자(쉼표, 콜론) list
    private ArrayList<String> delimiters = new ArrayList<>(Arrays.asList(",", ":"));

    public TextParser(String inputText) {
        this.inputText = inputText;
    }

    public String[] parseNumbers() {
        extractCustomDelimiter();
        String[] splitedInputTexts = splitByDelimiter();
        return splitedInputTexts;
    }

    private String[] splitByDelimiter() {
        // Split 위한 정규 표현식
        String re = String.join("|", delimiters);
        return this.inputText.split(re);
    }

    private void extractCustomDelimiter() {
        if (!(this.inputText.startsWith("//")) || !(this.inputText.indexOf("\\n") == 3)){
            return;
        }
        // 커스텀 구분자를 splice하고 입력값의 prefix(구분자 지정) 제거
        String customDelimiter = this.inputText.substring(2,3);
        this.inputText = this.inputText.substring(5);

        // 구분자 list에 추가
        this.delimiters.add(customDelimiter);
    }
}
