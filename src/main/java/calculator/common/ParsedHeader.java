package calculator.common;

import java.util.HashSet;
import java.util.Set;

//파싱된 결과를 담는 클래스
public class ParsedHeader {
    private final Set<String> customDelimiters;
    private final String numbersPart;
    
    public ParsedHeader(Set<String> customDelimiters, String numbersPart) {
        this.customDelimiters = new HashSet<>(customDelimiters);
        this.numbersPart = numbersPart;
    }
    
    public String getBodyValue() {
        BodyPart bodyPart = new BodyPart(numbersPart);
        return bodyPart.getValue();
    }
    
    public Set<String> getDelimiters() {
        DelimiterSet delimiterSet = new DelimiterSet(customDelimiters);
        return delimiterSet.getDelimiters();
    }
}
