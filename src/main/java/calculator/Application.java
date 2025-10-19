package calculator;
import java.util.Scanner;
import static java.lang.Integer.parseInt;

public class Application {
    public static int calculator(String[] arr){
        int answer = 0;
        for(String x : arr){
            answer += parseInt(x);
        }
        return answer;
    }
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Scanner sc = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String str = sc.nextLine();
        String arr[] = str.split(",|:");
        System.out.println("결과 : " + calculator(arr));
    }
}