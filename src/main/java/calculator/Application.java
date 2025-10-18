package calculator;

import camp.nextstep.edu.missionutils.*;

public class Application {

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        Validator.validateCustomDelimiter(input);

        String customDelimiter = null;
        if (input.contains("//") && input.contains("\\n")) {
            int index1 = input.indexOf("//");
            int index2 = input.indexOf("\\n");
            customDelimiter = input.substring(index1 + 2, index2);
            input = input.substring(index2 + 2);
        }

        input = input.replace(",", " ");
        input = input.replace(":", " ");
        if (customDelimiter != null) input = input.replace(customDelimiter, " ");
        String[] splits = input.split(" ");
        Validator.validatePositiveNumber(splits);
        System.out.println("결과 : " + Calculator.calculate(splits));
    }

    static class Calculator {
        static int[] convert(String[] splits) {
            int[] nums = new int[splits.length];
            for (int i = 0; i < splits.length; i++) {
                if (splits[i].isEmpty()) continue;
                nums[i] = Integer.parseInt(splits[i]);
            }
            return nums;
        }
        static int calculate(String[] splits) {
            int[] convertedNums = convert(splits);
            int result = 0;
            for (int i : convertedNums) {
                result += i;
            }
            return result;
        }
    }

    static class Validator {
        static void validateCustomDelimiter(String input) {
            if (input.contains("//") && input.contains("\\n")) {
                return;
            }
            if (!input.contains("//") && !input.contains("\\n")) return;
            throw new IllegalArgumentException();
        }

        static void validatePositiveNumber(String[] splits) {
            for (String s : splits) {
                if (s.isEmpty()) continue;
                try {
                    int num = Integer.parseInt(s);
                    if (num < 0) throw new IllegalArgumentException();
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException();
                }
            }
        }
    }
 }
