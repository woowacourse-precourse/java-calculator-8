# 구현 기능 목록

1. 입력받은 결과를 출력한다
2. 사용자로부터 문자열을 입력받는다
3. 사용자 입력을 쉼표, 콜론, 커스텀 구분자로 구분해 여러 개의 숫자로 파싱한다
4. List<Integer>의 합계를 계산한다
5. 주입받은 객체를 사용해 계산기의 로직 흐름을 제어한다
6. 애플리케이션에 필요한 객체를 생성하고 주입한다
7. 파싱된 문자열이 숫자인지 검증한다

# 각 객체의 역할

1. 사용자 입출력 기능
   1) OutputHandler
   2) InputHandler
   3) CalculatorIOHandler
2. 사용자 입력을 구분자로 파싱해 List<Integer>로 변환하는 역할
   1) UserInputNumbersParser
3. 숫자 리스트의 합계를 계산하는 역할
   1) ArithmeticLogicUnit
4. 주입받은 객체를 사용해 로직 흐름을 제어하는 역할
   1) Calculator
5. 계산기 애플리케이션의 시작점이자 객체를 생성하고 주입하는 역할
   1) Application
6. 파싱된 문자열이 숫자인지 검증하는 역할
   1) NumberValidator

# 객체 협력 그래프
```mermaid
graph TD;
    %% 노드 정의 (클래스)
    App[Application 🚀];
    Calc[Calculator 🧠];
    IO[CalculatorIOHandler ⌨️];
    Parser[UserInputNumbersParser 🔍];
    Validator[NumberValidator ✅];
    ALU[ArithmeticLogicUnit 🔢];

    %% 관계 정의 (의존성 주입 및 사용)
    App -- 생성 및 주입 --> Calc;
    App -- 생성 및 주입 --> IO;
    App -- 생성 및 주입 --> Parser;
    App -- 생성 및 주입 --> ALU;
    App -- 생성 및 주입 --> Validator;
    
    Parser -- 사용 --> Validator;
    
    Calc -- 사용 --> IO;
    Calc -- 사용 --> Parser;
    Calc -- 사용 --> ALU;
```