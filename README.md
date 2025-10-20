# java-calculator-precourse

# 목표
입력된 문자열에서 숫자를 추출해 덧셈 결과를 출력하는 계산기를 구현한다.

# 기능 목록
1. 빈 문자열 입력시 0을 반환한다. 예) "" -> 0
2. 쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 전달할 경우, 각 숫자의 합을 반환한다. 예) "1,2:3" -> 6
3. 커스텀 구분자를 지정할 수 있다. 구분자는 문자열 앞부분의 '//' 와 '\n' 사이에 위치한다. 예) '//;\n1;2;3' -> 6
4. 사용자가 잘못된 값을 입력할 경우 'IllegalArgumentException'을 발생시키고 프로그램을 종료한다.

# 프로그래밍 요구사항
1. JDK21버전에서 실행 가능해야 한다.
2. 프로그램의 시작점은 'Application' 클래스의 'main()' 메소드여야 한다.
3. 제공된 라이브러리('camp.nextstep.edu.missionutils')이외의 라이브러리 사용 금지
4. 'System.exit()' 호출 금지
5. 파일명, 패키지명, 클래스명은 변경하지 않는다.
6. Java Style Guide를 준수한다.
7. 입력은 'camp.nextstep.edu.missionutils.Console' 의 readline() 을 사용한다.