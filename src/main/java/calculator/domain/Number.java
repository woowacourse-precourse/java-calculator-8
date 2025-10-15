package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Number {

    private Integer numberHap;
    private List<Integer> numberList;

    public Number() {
        numberHap = 0;
        numberList = new ArrayList<>();
    }

    public Integer getNumberHap() {
        return numberHap;
    }

    public void insertNumber(Integer num){
        numberList.add(num);
    }

    public void addNumberHap(){
        int N = numberList.size();
        for (int i=0; i<N; i++){
            numberHap += (int) (numberList.get(i) *  Math.pow(10, N-i-1));
        }
        numberList.clear();
    }
}
