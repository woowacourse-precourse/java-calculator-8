package calculator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;

public class Calculator {
    private Set<Character> separators;

    public Calculator(){
        separators = new HashSet<>(List.of(',',':'));
    }

    public int calculate(String str){
        int num = 0;
        if(str.isEmpty()) return 0;

        for(char separator : separators){
            str = str.replace(separator,'+');
        }

        StringTokenizer st = new StringTokenizer(str,"+");
        while(st.hasMoreTokens()){
            String number = st.nextToken();

            if(number.charAt(0)<'0' || number.charAt(0)>'9'){
                throw new IllegalArgumentException("잘못된 값 입력됬습니다.");
            }

            num+=Integer.parseInt(number);
        }

        return num;
    }

    public boolean findNewSeparator(String str){
        // 숫자로 시작하는 경우
        if(str.charAt(0)>='0' && str.charAt(0)<='9') return false;

        // 구분자 추가 형식이 잘못된 경우
        if(str.length()<5 || str.charAt(0)!='/'
                || str.charAt(1)!='/' || str.charAt(3)!='\\' || str.charAt(4)!='n'){
            throw new IllegalArgumentException("잘못된 값 입력됬습니다.");
        }

        separators.add(str.charAt(2));
        return true;
    }

    public boolean isSeparator(char c){
        return separators.contains(c);
    }
}
