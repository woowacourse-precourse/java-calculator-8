package calculator;

import java.util.regex.Pattern;

public class StringSplitter {
    
    public String[] split(String input) {
        if (input == null || input.isEmpty()) {
            return new String[0];
        }
        
        input = input.trim();
        
        if (input.isEmpty()) {
            return new String[0];
        }
        
        String delimiter = "[,:]";
        String numbersPart = input;
        
        if (input.startsWith("//")) {
            DelimiterInfo delimiterInfo = parseCustomDelimiter(input);
            delimiter = delimiterInfo.delimiter();
            numbersPart = delimiterInfo.numbersPart();
        }
        
        return numbersPart.split(delimiter, -1);
    }
    
    private DelimiterInfo parseCustomDelimiter(String input) {
        int newlineIndex = input.indexOf("\\n");
        int newlineLength = 2;
        
        if (newlineIndex == -1) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
        }
        
        String customDelimiter = input.substring(2, newlineIndex);
        
        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자가 비어있습니다.");
        }
        
        if (customDelimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 글자만 가능합니다.");
        }
        
        String numbersPart = input.substring(newlineIndex + newlineLength);
        
        if (numbersPart.startsWith("//")) {
            throw new IllegalArgumentException("커스텀 구분자 형식이 중복되었습니다.");
        }
        
        String delimiter = Pattern.quote(customDelimiter);
        return new DelimiterInfo(delimiter, numbersPart);
    }
    
    private record DelimiterInfo(String delimiter, String numbersPart) {}
}

