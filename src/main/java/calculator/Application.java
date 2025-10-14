package calculator;

public class Application {

    public static void main(String[] args) {
        int sum = 0;
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = camp.nextstep.edu.missionutils.Console.readLine();
        if(str.isEmpty()){
            System.out.println(0);
            return;
        }
        // TODO: 계산
        System.out.println("결과 : " + sum);
    }
}
