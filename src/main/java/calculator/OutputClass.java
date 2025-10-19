package calculator;

/**
 * 출력 양식에 맞게 출력해주는 Class
 */
public final class OutputClass {

    public OutputClass() {}


    /**
     * 계산 결과를 지정된 출력 양식에 맞게 출력하는 메서드
     * @param result 계산 결과
     */
    public static void printResult(int result) {
        System.out.println("결과: " + result);
    }


}
