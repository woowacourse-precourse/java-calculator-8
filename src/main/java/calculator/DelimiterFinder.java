package calculator;

import java.util.Arrays;

public class DelimiterFinder {

    public String getDelimiter(String input){
        char[] inputArr = input.toCharArray();
        String ans = "";
        boolean isValid = true;

        if('0' <= inputArr[0] && inputArr[0] <= '9'){ //0번째 문자가 정수
            boolean haveDelimiter = false;

            for(int i=0; i<inputArr.length; i++){
                isValid = (inputArr[i] == ',') ||
                        (inputArr[i] == ':') ||
                        ('0' <= inputArr[i] && inputArr[i] <= '9');
                if(!isValid)
                    throw new IllegalArgumentException("유효하지 않은 입력입니다.");
                if((inputArr[i] == ',') || (inputArr[i] == ':'))
                    haveDelimiter = true;
            }
            if(haveDelimiter)
                ans = ",";
            else
                ans = "";

        } else { //0번째 문자가 정수가 아님
            if(inputArr[0] == '/' && inputArr[1] == '/'){

                int k = 2;
                StringBuffer sb = new StringBuffer();

                while(true){
                    if(k > inputArr.length || k+1 > inputArr.length){
                        isValid = false;
                        break;
                    }
                    if(inputArr[k] == '\\' && inputArr[k+1] == 'n')
                        break;
                    sb.append(inputArr[k]);
                    k++;
                }

                if(sb.isEmpty() || !(inputArr[k] == '\\' && inputArr[k+1] == 'n'))
                    isValid = false;

                ans = sb.toString();
            } else isValid = false;

            if(!isValid)
                throw new IllegalArgumentException("유효하지 않은 입력입니다.");
        }
        return ans;
    }
}
