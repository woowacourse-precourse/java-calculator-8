package calculator.convertor;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CustomCommand {
    private String cmd = "";

    public String findCommand(String line){
        if(line.startsWith("//\\n")){
            throw new IllegalArgumentException("입력된 커스텀 구분자가 없습니다.");
        }
        Pattern pattern = Pattern.compile("//(.*?)\\\\n");
        Matcher matcher = pattern.matcher(line);
        if(matcher.find() && matcher.group(1).equals(".")){
            throw new IllegalArgumentException("소수점(.)은 구분자로 사용할 수 없습니다");
        }
        this.cmd = matcher.group(1);
        System.out.println(cmd);
        return cmd;
    }

}
