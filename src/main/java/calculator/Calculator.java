package calculator;

public class Calculator {
    int str(String a) {
        int sum = 0;
        if (a.isEmpty()) {
            return 0;
        }
        String delimiter = "[,:]";
        if (a.startsWith("//")) {
            int index = a.indexOf("\\n");
            delimiter = a.substring(2, index);
            a = a.substring(index + 1);
        }
        for (String b : a.split(delimiter)) {
            int c = Integer.parseInt(b);
            if (c < 0) {

                throw new IllegalArgumentException();
            }
            sum += (c);

        }
        return sum;
    }
    //s를 받고 한 문자씩 나누고 더하고 반환 일단은
}
