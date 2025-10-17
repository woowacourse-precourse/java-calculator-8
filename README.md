# 문자열 덧셈 계산기
- 입력한 문자열에서 숫자를 추출하여 더하는 계산기를 구현한다.


## 구조
```
calculator/
├── input/                            # 입력 패키지
│   ├── Input                         # 구분자와 입력값을 관리하는 불변 도메인 클래스입니다.
│   ├── InputService                  # 입력의 프로세스를 진행하는 서비스 클래스입니다.
│   └── Numbers                       # 숫자 배열과 BigDecimal 여부를 필드로 가지며 검증 및 파싱을 담당하는 불변 도메인 클래스입니다.
├── calculate/                        # 계산 패키지
│   └── CalculateService              # 계산을 담당하는 클래스입니다.
├── outputService/                           # 출력 패키지
│    └── Output                       # 출력을 담당하는 클래스입니다.
├── Application                       # 애플리케이션 실행점입니다.
└──  ExceptionGenerator               # 예외를 중앙에서 발생시키는 클래스입니다.
```
## 기능 목록

### 입력
- String을 입력받는다.
- 커스텀 구분 및 입력값 검증을 실행한다.
- 검증을 통과하면 파싱을 실행한다.
- 양수 검증, 숫자 검증, 공백과 빈칸에 대한 처리를 한다.
- 파싱한 double배열을 반환한다.

#### 커스텀 구분자 식별
- 커스텀 형식의 정규식과 일치하는지 판단한다.
- 커스텀 형식일 경우 Input 도메인 클래스에 구분자와 커스텀 형식을 제거한 순수 입력값을 추출하여 반환한다.

#### 문자열 검증
- 구분자 검증을 실행합니다. 이 때 문자레벨의 양수 검증도 실행합니다.
- 검증 실패 시 ExceptionGenerator에서 IllegalArgumentException 예외를 발생시킨다.
- 빈칸은 예외를 발생시키지 않고 리턴한다.

#### 숫자 검증 및 파싱
- String을 파싱하여 순회하며 공백검증과 정밀도 검증을 실시합니다.
- String이 15자리가 넘으면 BigDecimal로 변환합니다.
- 숫자 크기 검증을 실행하여 double의 최대값보다 큰 숫자가 들어올 경우 IllegalArgumentException 예외를 발생시킵니다.
- 숫자 레벨의 양수 검증을 실행합니다.
- Numbers 클래스에 숫자 배열과 BigDecimal 포함 여부를 담아 반환합니다.

### 계산
- number 배열을 입력받아 덧셈을 시작합니다.
- BigDecimal이 전달되었으면 BigDecimal로 계산을 실행한다.
- BigDecimal이 전달되지 않았으면 double로 계산을 실행하며 15자리가 넘으면 BigDecimal로 다시 계산을 실행한다.
- 계산 결과를 반환한다.

### 출력
- 결과가 BigDecimal일 경우 지수 표기법을 활용하여 출력한다.
- 결과가 double일 경우 기본 숫자 표기로 출력한다.
- 소숫점이 0일경우 제거하고 정수만 반환한다.

### 예외발생기
- 모든 예외는 중앙의 ExceptionGenerator 클래스에 넘기고 발생시킨다.
- 모든 예외를 IllegalArgumentException로 발생시킨다.

## 구현 고려사항

### 검증의 종류 
- 구분자 검증
- 양수 검증 : 양수는 0보다 큰 모든 실수로 소수도 포함가능하다
- 숫자 크기 검증 : double의 최대값보다 큰 숫자가 들어올 경우 IllegalArgumentException 예외를 발생시킨다.
- 정밀도 검증 : String의 길이가 15자리가 넘을 경우 BigDecimal로 변환한다.
- 공백, 빈칸 검증 : double으로 변환 시 검증된다.