package calculator.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Separator {

    private Integer cnt;
    private List<String> separatorList;
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.*?)\\n");


    public Separator(){
        cnt = 0;
        separatorList = new ArrayList<>();
    }

    public boolean isSeparatorExist(String str){
        return separatorList.contains(str);
    }

    public String saveCustomSeparator(String str){
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(str);
        while (matcher.find()){
            String customS = matcher.group(1);
            separatorList.add(customS);
            str = str.replace(matcher.group(0), customS);
        }
        return str ;
    }
}
