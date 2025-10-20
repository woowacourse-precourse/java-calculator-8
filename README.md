#문자열 덧셈 계산기

##사용라이브러리
-camp.nextstep.edu.missionutils 

##기능목록

###입력 기능
-[x]:사용자로부터 문자열 입력받기

###입력 세부사항
-[x]:""빈 문자열일이 0으로 반환한다
-[x]:"1,2"쉼표로 구분자를 가지는 문자열의 경우 각 숫자의 합을 반환한다
-[x]:"1,2,3"쉼표와 콜론을 구분자로 가지는 문자열의 경우 각 숫자의 합을 반환한다

###커스텀 구분자 입력 세부사항
-[]:문자열 앞부분의 "//"와 "\n"사이에 위치하는 문자를 커스텀 문자로 사용한다
-김영한의 실전자바 중급 주요메서드1에서 참고했음
###함수
-숫자만 더하여 그 값을 반환한다

###검증 기능
-[x]:사용자가 잘못된 값을 입력할 경우 IllegalArgumentException 발생

###검증 세부사항
-[x]:음수 입력시 IllegalArgumentException 발생
-[x]:숫자가 아닌 값 입력시 IllegalArgumentException 발생

###출력 기능
-[x}:입력값의 합 값을 "결과 : 6"으로 반환한다

###출력 세부사항
-[x]:"결과: 6"으로 출력한다


##구현하면서 겪은 문제 

###문제1
-[x]:console api���� 문자에 오류 발생



###해결방향
-구글링 : camp nextstep edu missionutils console readline 문자깨짐

###해결시도
-Intellij를 이용해 file>setting>editor>file encoding>utf-8(실패)
-제어판>시계 및 국가>국가 또는 지역>관리자옵션>시스템 로컬 변경>Beta:세계 언어 지원을 위해 Unicode UTF-8사용 클릭(성공)

###문제2
-구분자를 기준으로 분리한 각 숫자의 합

###문제2 시도방법
-replace()함수인 문자열값을 다른값으로 변환하는것을 사용해봄 값대신 +을 사용할 수 없기때문에 실패
-김영한의 string 중급 문법  25장 -String클래스 주요메서드2   split()로 잘라보았다

###문제3
int number = Integer.parseInt(number);의 number쪽의  오류발생

###문제3 시도방법
-구글링 :Variable 'number' is already defined in the
-한 변수를 두번 선언하지않아야한다

##리팩토링

###리팩토링1
-문자열덧셈 계산기인데 습관처럼 int형으로 함수를 만들었는데  string으로 바꾸었다

###풀리퀘스트 오류
