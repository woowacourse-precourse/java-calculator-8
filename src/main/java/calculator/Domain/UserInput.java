package calculator.Domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserInput {
    private static String userInput;
    private static List<String> delimiters = new ArrayList<>(Arrays.asList(",",":"));   //기본 구분자 삽입

    public String getUserInput() {
        return userInput;
    }

    public void setUserInput(String userInput) {
        this.userInput = userInput;
    }

    public List<String> getDelimiters() {
        return delimiters;
    }

    public void setDelimiters(List<String> delimiters) {
        this.delimiters = delimiters;
    }

    public void addDelimiter(String customDelimiter){
        delimiters.add(customDelimiter);
    }
}
