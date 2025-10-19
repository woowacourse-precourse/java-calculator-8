# 우아한 테크코스 프리코스 1주차

[문자열 덧셈 계산기]

## 구현할 기능 목록

-쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 전달하는 경우 구분자를 기준으로 분리한 각 숫자의 합을 반환한다.
앞의 기본 구분자(쉼표, 콜론) 외에 커스텀 구분자를 지정할 수 있다. 커스텀 구분자는 문자열 앞부분의 "//"와 "\n"
-사이에 위치하는 문자를 커스텀 구분자로 사용한다.
-사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다.

1. 입력받기
   -[o] --- Console 이용해 구분자와 숫자 한 줄 통째로 받기 (문자열)

2. 문제 조건 맞춰 처리
   -[o] --- 입력값 공백일 경우 결과 : 0 출력
   -[o] --- startsWith, contains이용하여 "//" "\n" 확인
   -[o] --- (startsWith("//") true && contains("\n") true) 이면 String customDelimiter에 커스텀 구분자 저장후 구분자 등록
   -[o] --- Pattern.quote()메소드 활용하여 다양한 문자들 text로 변환
   -[o] --- 커스텀 없으면 , : 만 저장 후 split()함수 이용
   -[o] --- split() 함수를 이용하여 String[] getNumber로 구분된 문자열 넣기
   -[o] --- getNumber 에 있는 문자들을 int[]형태로 number에 저장.
   -[o] --- 음수가 검출되면 IllegalArgumentException 발생 어플리케이션 종료
   -[o] --- 정수로 변환이 불가한 경우 IllegalArgumentException 발생 어플리케이션 종료
   -[o] --- String[] 에 있는 모든 숫자의 합 int sum구현

3. 결과 출력
   -[o] --- 총 합 int sum 출력.

4. 테스트 작성
   -[o] --- test 기능 코드 구현
