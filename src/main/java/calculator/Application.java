package calculator;

import java.util.regex.Pattern;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String line = Console.readLine();

        if(line.length()==0){
            System.out.println("결과 : 0");
            return;
        }

        String delimiter = "[,:]";

        if (line.startsWith("//")){
            char custom = line.charAt(2);
            delimiter = "[,:]|" + Pattern.quote(String.valueOf(custom));
            line = line.substring(5);
        }

        String [] lineparts = line.split(delimiter);

        int sum = 0;

        for(String numbers : lineparts){
            if (!numbers.matches("-?\\d+")){
                throw new IllegalArgumentException();
            }
            int num = Integer.parseInt(numbers);
            if (num<0){
                throw new IllegalArgumentException();
            }
            sum += num;
        }
        System.out.println("결과 : "+sum);
        }
    }
