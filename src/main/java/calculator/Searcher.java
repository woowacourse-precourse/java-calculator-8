package calculator;
import java.util.ArrayList;
public class Searcher {


    public void excute(String str){
        int sum=0;
        ArrayList<String> list = new ArrayList<>();
        list.add(",");
        list.add(":");


        if(str.charAt(0)=='/'){
            int idx=2;
            if(str.charAt(1)=='/') {
                while(true){
                    if(idx==str.length()) throw new IllegalArgumentException("잘못된 문자열 입니다.");
                    if(idx+1<str.length() && str.charAt(idx)=='\\' && str.charAt(idx+1)=='n'){//종료 문자열 찾으면 집어 넣기
                        System.out.println(str.substring(2,idx));
                        list.add(str.substring(2,idx));
                        idx+=2;
                        break;
                    }

                    idx++;
                }
            }
            else throw new IllegalArgumentException("잘못된 문자열 입니다.");

            boolean isNumber = false;
            boolean isString = false;
            String  tmp = "";
            for(int i=idx;i<str.length();i++){
                char ch=str.charAt(i);
                if(Character.isDigit(ch)){
                    if(isString) {
                        if(!list.contains(tmp)) throw new IllegalArgumentException("잘못된 문자열 입니다.");
                        isNumber=true;
                        isString=false;
                        tmp="";
                        tmp+=ch;
                    }
                    else{
                        isNumber=true;
                        tmp+=ch;
                    }
                }
                else{
                    if(isNumber){
                        sum+=Integer.parseInt(tmp);
                        isNumber=false;
                        isString=true;
                        tmp="";
                        tmp+=ch;
                    }
                    else{
                        isString=true;
                        tmp+=ch;
                    }
                }
            }
            if(isNumber) sum+=Integer.parseInt(tmp);
            if(isString && !list.contains(tmp)) throw new IllegalArgumentException("잘못된 문자열 입니다.");
            System.out.println("결과 : " + sum);
        }
        else {
            int idx = 0;
            boolean isNumber = false;
            boolean isString = false;
            String tmp = "";
            for (int i = idx; i < str.length(); i++) {
                char ch = str.charAt(i);
                if (Character.isDigit(ch)) {
                    if (isString) {
                        if (!list.contains(tmp)) throw new IllegalArgumentException("잘못된 문자열 입니다.");
                        isNumber = true;
                        isString = false;
                        tmp = "";
                        tmp += ch;
                    } else {
                        isNumber = true;
                        tmp += ch;
                    }
                } else {
                    if (isNumber) {
                        sum += Integer.parseInt(tmp);
                        isNumber = false;
                        isString = true;
                        tmp = "";
                        tmp += ch;
                    } else {
                        isString = true;
                        tmp += ch;
                    }
                }
            }
            if (isNumber) sum += Integer.parseInt(tmp);
            if(isString && !list.contains(tmp)) throw new IllegalArgumentException("잘못된 문자열 입니다.");
            System.out.println("결과 : " + sum);
        }
    }
}
