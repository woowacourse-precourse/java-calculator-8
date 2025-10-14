package calculator;
import java.util.*;
public class StringSplitter {
    private String text;

    public StringSplitter(String text) {
        this.text = text;
    }



    public String findDelimiter(){
        if(findStart() == -1){
            return null;
        }
        if (findEnd() == -1){
            return null;
        }
        return text.substring(findStart()+2, findEnd());
    }

    public int findStart(){
        return text.indexOf("//");
    }
    public int findEnd(){
        return text.indexOf("\\n");
    }
}
