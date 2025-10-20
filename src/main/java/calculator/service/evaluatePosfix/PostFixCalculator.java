package calculator.service.evaluatePosfix;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

//사용자입력 중위식방식입력을 내부 후위식으로 처리하기
public class PostFixCalculator {
    public static List<String> infixToPostfix(String expression) {
        List<String> output = new ArrayList<>();
        Stack<String> stack = new Stack<>();
        String[] tokens = expression.split("(?<=[-+*/])|(?=[-+*/])");
        for (String token : tokens) {
            if (token.matches("\\d+")) {
                output.add(token);
            } else if (token.equals("+")) {
                while (!stack.isEmpty()) {
                    output.add(stack.pop());
                }
                stack.push(token);
            }
        }
        while (!stack.isEmpty()) {
            output.add(stack.pop());
        }
        return output;
    }

    public static int evaluatePostfix(List<String> postfix) {
        Stack<Integer> stack = new Stack<>();
        for (String token : postfix) {
            if (token.matches("\\d+")) {
                stack.push(Integer.parseInt(token));
            } else if (token.equals("+")) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(a + b);
            }
        }
        return stack.pop();
    }
}
