# java-calculator-precourse

## 문자열 계산기 구현 요구사항

### 1단계: 빈 문자열 처리
- 입력이 빈 문자열("")인 경우 IllegalArgumentException을 발생시킵니다.
- 예외 발생 시 애플리케이션을 종료합니다.

### 2단계: 기본 구분자로 숫자 추출 및 합산
- 사용자가 입력한 문자열에서 숫자를 추출해 합산합니다.
- 기본 구분자는 쉼표(,)와 콜론(:)입니다.

### 3단계: 예외 처리
- 숫자가 아닌 값이 포함된 경우 IllegalArgumentException을 발생시킵니다.
- 음수 입력은 허용되지 않으며, IllegalArgumentException을 발생시킵니다.
- 예외 발생 시 애플리케이션을 종료합니다.

### 4단계: 커스텀 구분자 기능
- 문자열 앞부분에 //와 \n 사이에 위치한 문자를 커스텀 구분자로 인식합니다.
- 형식: //[구분자]\n[숫자들]
- 커스텀 구분자와 기본 구분자를 함께 사용할 수 있습니다.

### 5단계: 입출력 통합
- 입력: camp.nextstep.edu.missionutils.Console.readLine()
- 출력: System.out.println()으로 결과 출력
- Application 클래스의 main 메서드에서 구현합니다.