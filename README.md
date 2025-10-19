# java-calculator-precourse

## 기능 요구 사항

- [x] 쉼표(,) 또는 콜론(:)을 구분자로 가지는 문자열을 전달하는 경우 구분자를 기준으로 분리한 각 숫자의 합을 반환한다.
    - "" 로 입력된 경우 0으로 반환 주의
    - 중간에 띄어쓰기 없음
    - 여러 종류의 구분자를 혼재해서 사용할 수 있음
    - 모든 입력값은 양수여야 함
- [x] 기본 구분자 외에 커스텀 구분자를 지정할 수 있다 : 문자열 앞부분의 "//"와 "\n" 사이에 위치하는 문자를 커스텀 구분자로 사용한다.
    - 커스텀 구분자는 1 char만 가능하도록 제약 걸기 (띄어쓰기도 가능)
    - : 또는 ,를 지정한 경우에는 무시 (예외 발생X)
- [x] 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료

## 구현할 기능 목록

- 프로그램이 시작하면 Application가 controller를 호출
- [x] 문자열 앞부분이 바로 숫자로 시작하는 경우
    - [x] 쉼표(,) 또는 콜론(:)으로 문자열 파싱하여 String[] 을 반환한다.
    - [ ] ~~쉼표(,), 콜론(:), 숫자 이외의 문자가 포함된 경우 예외 발생~~ => 나중에 List<Integer> 에서 검증
    - [x] 주의 : "" 또는 구분자로만 입력된 경우 빈 Arrays 반환
    - [x] 주의 : 입력값이 null인 경우 예외 발생
- [x] 문자열 앞부분이  "//"와 "\n" 로 시작하는 경우
    - [x] 정상 입력된 경우 모든 구분자들을 기준으로 split한 String[] 을 반환한다.
    - [ ] ~~이 사이에 한 개의 문자만 존재하는지 확인~~ 여러 개의 문자가 들어온 경우, 각각의 문자를 모두 커스텀 구분자로 등록한다.
    - [ ] ~~한 개의 문자가 아닌 경우 예외 발생~~
    - [x] 주의 : 띄어쓰기로 구분자가 될 수 있음
    - [x] 주의 : 쉼표(,) 또는 콜론(:)이 온 경우 예외가 발생하지 않음 => Set 자료형을 통해 구분자를 관리
- [x] String[] 을 순회하며 모두 0 또는 양의 정수인지 확인한다.
    - [x] 음수 있으면 예외 발생
    - [x] 숫자가 아닌 문자가 있어도 예외 발생
    - [x] 모두 정수이면 List<Integer>로 변환 후 반환한다.
- [x] List<Integer>의 모든 정수들을 합하여 합한 값을 반환한다.

## Refactoring 
- [x] InputView 분리
  - 사용자 입력(Console.readLine()) 책임을 InputView 클래스로 이동
  - 사용자 입력이 null 인지 아닌지만 검증
- [x] 다형성 활용한 parse() 분기 처리
  - parse() 로직을 인터페이스(Parser) 기반으로 분리
  - 각 구현체의 parse() 메서드에서 blank, empty 관련 분기 처리 진행
- [x] Converter 객체로 책임 분리
  - 문자열 → 숫자 변환 로직을 IntegerConverter로 분리
- [x] SumOperator 객체로 책임 분리
  - 합계 계산 로직(sum())을 별도 SumOperator 객체로 이동
- [x] OutputView 분리
  - 결과 출력(System.out.println)을 OutputView 클래스로 이동


## Class Diagram
![class-diagram](images/class-diagram.png)

### MVC 아키텍처 기반 Class Diagram
![mvc-class-diagram](images/mvc-class-diagram.png)