# java-calculator-precourse

### 기능 목록 
1. 입출력(I/O)
   - 프로그램 시작시, "덧셈할 문자열을 입력해 주세요." 메시지 출력한다.
   - camp.nextstep.edu.missionutils.Console.readLine() 을 통해 사용자 입력 받음
   - 최종 계산 결과 반환시, "결과 : {숫자}" 형식에 맞춰 출력한다.
   
2. 문자열 파싱 및 덧셈(Parsing and   Calculation)
   - 쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 입력받은 경우, 구분자(쉼표, 콜론)를 기준으로 문자열을 분리하고, 각 숫자의 함을 반환
   - //와 \n 사이의 문자를 커스텀 구분자 지정
   
3. 입력 유효성 검증 및 예외 처리 (Validation and Exception Handling)
   - 입력 문자열이 비어있는 경우, 0 반환
   - 음수 값을 입력할 경우, IllegalArgumentException 발생
   - 분리된 문자열이 양의 정수 또는 0이 아닐 경우, IllegalArgumentException 발생
   - 예외 발생하는 경우, 프로그램은 즉시 종료