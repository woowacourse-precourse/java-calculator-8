package calculator.io;

import java.util.ArrayList;
import java.util.List;

public class Output {

    private String[] token;

    public void output(int a) {
        System.out.println("결과 : " + a);
    }

    public void output(String[] token) {
        this.token = token;
        System.out.println("결과 : " + sum(map()));
    }

    private List<Integer> map() {
        List<Integer> result = new ArrayList<>();

        for (String s : token) {
            try {
                result.add(Integer.valueOf(s));
            } catch (NumberFormatException e) { // ex) 숫자 형태가 아닌 경우 ex) 숫자 사이 공백, 문자, 특수 문자 등
                exception("올바른 값을 입력해주세요.(공백과 문자 X)");
            }

            if (result.getLast() <= 0) { // 입력 값은 구분자와 양수로 구성됨 -> 음수와 0은 예외처리
                exception("양수를 입력해주세요");
            }
        }

        if (result.isEmpty()) { // 입력 값이 구분자로만 구성된 경우 ex) ",,,"
            exception("올바른 값을 입력해주세요.");
        }

        return result;
    }

    private int sum(List<Integer> list) {
        int sum = 0;
        for (Integer i : list) {
            sum += i;
        }
        return sum;
    }

    private void exception(String s) {
        throw new IllegalArgumentException(s);
    }
}
