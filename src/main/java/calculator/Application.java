package calculator;

import java.util.*;
import java.util.regex.*;

/*  입력 테스트
    100a//a\n//b\n100b100,100:100
    1,//a\na2:3
    1000000a100000b10000c1000d100e10f1g//a\n//b\n//c\n//d\n//e\n//f\n//g\n
    100,100,100,100,100,
    100:100:100:100:100:
    :::::
    ,,,,,
    1,1,1,1:1:1:
    1:::::1
    1.....1
    1a//a\n
    a1//a\n
    1a1a1a//a\n
 */

public class Application {
    public static void main(String[] args) {
        //구분자 필터링 리스트
        List<Character> lstFilter = new ArrayList<>();
        lstFilter.add(',');
        lstFilter.add(':');

        //입력받기
        System.out.println("덧셈할문자열을 입력해 주세요.");
        Scanner scan = new Scanner(System.in);
        String str = scan.nextLine();

        //정규식 탐색
        String strCustom = "//(.*?)\\\\n";
        Pattern pat = Pattern.compile(strCustom);
        Matcher mat = pat.matcher(str);

        //커스텀구분자 추가 및 검사
        while(mat.find()){
            String temp = mat.group(1);

            //만약 2자이상의 커스텀구분자가 존재하면 오류 출력
            if(temp.length() > 1) throw new IllegalArgumentException("Extra Lenght");

            //문제가 없는 경우, 커스텀구분자 테이블 추가
            lstFilter.add(temp.charAt(0));
        }

        //커스텀구분자설정 문자열 삭제
        str = mat.replaceAll("");
        /*  커스텀구분자 삭제 디버깅
        System.out.printf("문자열 가공결과 : %s\n", str);
         */

        //문자열 검사 및 결과 알고리즘
        int res = 0;
        Stack<Character> stkChar = new Stack<>();

        for(var a : str.toCharArray()){
            //유효한 문자인지 검사
            if(a >= '0' && a <= '9'){
                stkChar.push(a);
            }else{
                //구분자에 해당하는지 확인
                boolean chk = false;
                for(var b : lstFilter){
                    /* 구분자 검색 디버깅
                    System.out.printf("현재(%c) 구분자(%c) 값(%b)\n",a, b, a == b ? true : false);
                     */
                    if(a == b){
                        chk = true;
                        break;
                    }
                }
                if(chk){
                    //구분자임을 확인, stack flush하여 결과 값에 더함
                    res += stackFlush(stkChar);
                }else{
                    //허용되지않은 문자 감지
                    throw new IllegalArgumentException("Wrong Char : " + a);
                }
            }
        }

        if(!stkChar.empty()) res += stackFlush(stkChar);
        System.out.printf("결과 : %d", res);
    }

    public static int stackFlush(Stack<Character> stk){
        int streak, res;
        streak = 1;
        res = 0;

        while(!stk.empty()){
            int val = stk.peek() - 48;

            val = val * streak;
            streak *= 10;
            res += val;

            stk.pop();
        }

        return res;
    }
}
