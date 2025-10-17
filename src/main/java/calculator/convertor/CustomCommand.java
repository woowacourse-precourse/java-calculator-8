package calculator.convertor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CustomCommand {
    private String cmd = "";

    public String findCommand(String line){
        Pattern pattern = Pattern.compile("//(.*?)\\\\n"); // //와 \n 사이 문자열 캡처
        Matcher matcher = pattern.matcher(line);
        if (matcher.find()) {
            this.cmd = matcher.group(1); // → command123, test
        }
        return cmd;
    }

}
