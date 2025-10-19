# java-calculator-precourse

## 구현 기능 목록

### 1. 입력 (InputHandler)
    - 사용자의 계산 요청을 Console을 통해서 입력받습니다.
    - 사용자의 요청을 String 형태로 Converter에게 건냅니다.

### 2. 문자를 숫자 형태로 변환 (Converter)
    - String 형태의 계산 요청을 계산해야할 양수로 변환합니다.
    - 유효하지 않은 입력이라면 IllegalArgumentException을 발생시키고 프로그램을 종료한다.
        -- 기본 구분자는 ',', ':' 입니다.
        -- "문자를 커스텀 구분자로 사용" 이기 때문에 한 문자만 입력으로 받을 수 있습니다.
        -- 구분자를 통해 구분하더라도 숫자가 아닌 값이 존재하면 유효하지 않은 입력입니다.
    - 성공적으로 양수로 변환했다면 Controller에게 건냅니다.

### 3. 사용자의 계산기 요청을 매핑 (Controller)
    - 계산 요청을 Service 계층에 넘깁니다.

### 4. 사용자의 계산기 요청에 대한 비즈니스 로직을 수행 (Service)
    - Serivce 계층에서는 비즈니스 로직을 수행하고 계산 결과를 Controller에 반환합니다.
    - 계산할 수 없다 이는 곧 유효하지 않은 계산 요청이기 때문에 IllegalArgumentException을 발생시키고 프로그램을 종료합니다.

### 5. 출력 (OutputHandler)
    - Controller로 부터 반환된 입력을 String 형태로 Console에 출력합니다.
