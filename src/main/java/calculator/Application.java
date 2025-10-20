package calculator;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    private static String findCustomSplitter(String input) {
        Pattern pattern = Pattern.compile("^//(.*?)\\\\n");
        Matcher matcher = pattern.matcher(input);

        if (matcher.find()) {
            String splitter = matcher.group(1).trim();
            if(splitter.isEmpty()) {
                throw new IllegalArgumentException("splitter.empty");
            }
            return splitter;
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력해주세요.");
        String input = sc.nextLine();
        System.out.println(findCustomSplitter(input));
    }
}
