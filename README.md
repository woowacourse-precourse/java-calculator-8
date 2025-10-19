# java-calculator-precourse



1. 구현할 기능 목록

입력
- 사용자로부터 문자열을 입력받는다
- 빈 문자열 입력 시 0을 반환한다

구분자 처리
- 기본 구분자(쉼표, 콜론)로 숫자를 분리한다
- 커스텀 구분자("//구분자\n숫자") 형식을 파싱한다
- 커스텀 구분자가 있으면 기본 구분자와 함께 사용한다

계산
- 분리된 문자열을 정수로 변환한다
- 모든 숫자의 합을 계산한다

예외 처리
- 음수 입력 시 IllegalArgumentException 발생
- 숫자가 아닌 값 입력 시 IllegalArgumentException 발생
- 잘못된 커스텀 구분자 형식 시 IllegalArgumentException 발생

출력
- 계산 결과를 "결과 : {합계}" 형식으로 출력한다