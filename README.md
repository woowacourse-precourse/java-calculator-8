# java-calculator-precourse

## 체크리스트
* 입력값을 Console.readLine()으로 입력받는다.
* 입력이 비어있거나 null이면 결과는 0을 반환한다.
* 기본 구분자(, , :)로 문자열을 분리한다.
* "//"로 시작하는 경우 커스텀 구분자를 추출한다.
* 커스텀 구분자가 있으면 해당 구분자로 문자열을 분리한다.
* 분리된 각 요소를 정수로 변환한다.
* 숫자가 아닌 값이 있으면 IllegalArgumentException을 발생시킨다.
* 음수가 포함된 경우 IllegalArgumentException을 발생시킨다.
* 모든 숫자의 합을 계산한다.
* 결과를 "결과 : [sum]" 형식으로 출력한다.