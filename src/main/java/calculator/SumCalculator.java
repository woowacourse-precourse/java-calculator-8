package calculator;

import java.util.List;

/**
 * 숫자 리스트의 합계를 Sum으로 계산해주는 Class
 * - 숫자 리스트가 비어 있거나, 조건이 안맞거나, 합산 에러 등은 예외로 처리
 */
public final class SumCalculator {

    public SumCalculator(){}


    /**
     * 숫자 리스트의 합계를 반환하는 메서드
     * - 빈 리스트거나 유효성 검증에 실패할 경우, IllegalArgumentException 예외 발생
     * - 합산 결과가 Integer 범위를 벗어날 경우, IllegalArgumentException 예외 발생
     * @param numbers 숫자 리스트
     * @return 합계
     * @throws IllegalArgumentException 빈 리스트거나 유효성 검증에 실패할 경우, 합산 결과가 Integer 범위를 벗어날 경우
     */
    public static int sumOf(List<Integer> numbers){

        //유효성 검증
        if (numbers == null || numbers.isEmpty()) {
            throw new IllegalArgumentException("숫자 리스트가 비어 있습니다.");
        }

        int sum = 0;

        for (int n : numbers) {

            // 합산 결과가 Integer 범위를 벗어날 경우, 예외 발생
            if (n > 0 && sum > Integer.MAX_VALUE - n) {
                throw new IllegalArgumentException("합산 결과가 Integer 범위를 벗어납니다.");
            }
            sum += n;
        }
        return sum;

    }


}
