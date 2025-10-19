package calculator;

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

        String delimiter = "[,;]";

        String [] lineparts = line.split(delimiter);

        int sum = 0;

        for(String numbers : lineparts){
            int num = Integer.parseInt(numbers);
            sum += num;
        }
        System.out.print(sum);
        }
    }
