package calculator;

import java.util.ArrayList;
import java.util.List;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        //문자열 받기
         String str=readLine();
         //기본 구분자로 구분
        List<String> list= List.of(str.split("[,:]+"));


    }
}
