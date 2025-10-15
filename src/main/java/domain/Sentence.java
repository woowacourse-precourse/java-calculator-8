package domain;

import java.util.ArrayList;
import java.util.List;

public class Sentence {
    private String sentence;
    private List<String> separators;

    public Sentence(String sentence) {
        this.sentence = sentence;
        this.separators = new ArrayList<>();
        this.separators.add(",");
        this.separators.add(":");
    }

    public String getSentence() {
        return sentence;
    }

    public void addSeparator(String separator) {
        this.separators.add(separator);
    }
}
