package calculator.exception;

import calculator.controller.Message;
import net.bytebuddy.matcher.StringMatcher;

import java.util.NoSuchElementException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {

    // 사용자 입력값이 숫자 또는 //로 시작하지 않으면 에러처리
    public static void checkFirst(String inputMessage){
        Pattern pattern=Pattern.compile("^[0-9]|//");
        Matcher matcher=pattern.matcher(inputMessage);
        if (!matcher.find()){
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_FORMAT.getMessage());
        }

    }

    // 사용자 입력값이 숫자로 끝나지 않으면 에러처리
    public static void checkLast(String inputMessage){
        Pattern pattern=Pattern.compile("[0-9]$");
        Matcher matcher=pattern.matcher(inputMessage);
        if (!matcher.find()){
            throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT_FORMAT.getMessage());
        }


    }


}
