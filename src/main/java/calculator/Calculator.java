package calculator;

public class Calculator {
    int str(String a){
        int sum = 0;
        if(a.isEmpty()){
            return 0;
        }
        for(String b : a.split("[,:]")){
            int c = Integer.parseInt(b);
            if(c < 0){

                throw new IllegalArgumentException();
            }
            sum += (c);

        }
        return sum;
    }
    //s를 받고 한 문자씩 나누고 더하고 반환 일단은
}
