# java-calculator-precourse
# 문자열 덧셈 계산기

## 기능 요구 사항

1. 사용자가 입력하는 값은 camp.nextstep.edu.missionutils.Console의 readLine()을 활용하여 쉼표(`,`) 또는 콜론(`:`)을 구분자로 가지는 문자열을 전달하는 경우, 각 숫자의 합을 반환한다.

2. 기본 구분자 외에도 커스텀 구분자를 지정할 수 있도록 한다.
커스텀 구분자는 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자를 커스텀 구분자로 사용한다.

3. 잘못된 값(음수 또는 숫자가 아닌 값)을 입력할 경우 `IllegalArgumentException`을 발생시킨다.