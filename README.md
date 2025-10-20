# java-calculator-precourse

## 개요

입력받은 문자열을 구분자로 분리하여 숫자들의 합을 계산하는 콘솔 프로그램입니다.
기본 요구사항을 충족하며, 확장 가능한 입력/출력 구조를 적용했습니다.

---

## 필수 기능 (과제 요구사항)

### 1. 기본 구분자 지원

- 쉼표(`,`) 또는 콜론(`:`)을 구분자로 사용
- 예: `"1,2:3"` → 결과: `6`

### 2. 커스텀 구분자 지원

- `"//"와 "\n"` 사이에 위치한 문자를 커스텀 구분자로 인식
- 예: `"//;\n1;2;3"` → 결과: `6`

### 3. 빈 문자열 처리

- 빈 문자열 또는 null 입력 시 `0` 반환

### 4. 예외 처리

- 음수 입력 시 `IllegalArgumentException` 발생
- 잘못된 숫자 형식 입력 시 `IllegalArgumentException` 발생

### 5. 입출력 형식

- 입력: `Console.readLine()` 사용
- 출력: `"결과 : 6"` 형식

---

## 실행 예시

### 기본 기능

**쉼표 구분자**

```
덧셈할 문자열을 입력해 주세요.
1,2,3
결과 : 6
```

**콜론 구분자**

```
덧셈할 문자열을 입력해 주세요.
1:2:3
결과 : 6
```

**혼합 구분자**

```
덧셈할 문자열을 입력해 주세요.
1,2:3
결과 : 6
```

**커스텀 구분자**

```
덧셈할 문자열을 입력해 주세요.
//;\n1;2;3
결과 : 6
```

**음수 예외**

```
덧셈할 문자열을 입력해 주세요.
1,-2,3
Exception in thread "main" java.lang.IllegalArgumentException: 음수는 입력할 수 없습니다: -2
```

---

## 구현 기능 목록

### 1. 프로그램 진입점

`Application.java`

- 전체 실행 흐름 제어
- 의존성 주입 및 객체 생성

### 2. 입력 처리

**InputDevice**

- `Console.readLine()`으로 사용자 입력 받기
- 메타데이터 추출 및 제거
- 입력 형식에 맞는 전략 선택

**DelimiterStrategy 구현체**

- `DelimiterExtractor`: 커스텀 구분자 처리
- `BasicDelimiterStrategy`: 기본 구분자 처리

**CompositeDelimiterStrategy**

- 여러 전략을 체인 형태로 실행
- 첫 번째 매칭되는 전략으로 파싱 수행

### 3. 파싱

**InputParser**

- 문자열을 구분자로 분리
- 숫자 변환 및 연산 수행
- 빈 문자열 처리 (0 반환)

**ParseContext**

- 입력 문자열, 정규식, 메타데이터를 하나의 컨텍스트로 관리
- 오버로딩 생성자로 유연한 객체 생성

**RegexFactory**

- 기본 구분자 정규식 생성 (`,|:`)
- 커스텀 구분자 안전 처리 (`Pattern.quote()`)

### 4. 검증

**NumberValidator**

- 음수 검증
- null/빈 문자열 검증

**NumberParser**

- 문자열을 정수로 변환
- 변환 실패 시 예외 발생

### 5. 출력

**OutputDevice**

- 안내 메시지 출력
- 결과 출력

---

## 설계 특징

### 확장 가능한 입력 처리

**Strategy 패턴 적용**

- 입력 형식마다 독립적인 전략 객체 구현
- 새로운 입력 형식 추가 시 기존 코드 수정 불필요
- DelimiterStrategy 인터페이스 구현 후 Factory에 등록

**Chain of Responsibility 패턴**

- CompositeDelimiterStrategy가 등록된 전략들을 순차 탐색
- 첫 번째 매칭되는 전략으로 처리
- 전략 추가/제거가 용이

#### 확장 예시

##### 새로운 입력 형식 추가 (json)

1. DelimiterStrategy 구현

```java
public class JsonDelimiterStrategy implements DelimiterStrategy {
    @Override
    public boolean hasCustomDelimiter(String input) {
        return input.endsWith(".json");
    }

    @Override
    public ParseContext parse(String input) {
        // JSON 파싱 로직
    }
}
```

2. Factory에 등록

```java
public static List<DelimiterStrategy> defaultStrategies() {
    return List.of(
            new DelimiterExtractor(),
            new JsonDelimiterStrategy(),  // 추가
            new BasicDelimiterStrategy()
    );
}
```

---

## 프로젝트 구조

```
calculator/
├── Application.java                    # 프로그램 진입점
├── input/
│   ├── device/
│   │   └── InputDevice.java           # 입력 처리
│   └── strategy/
│       ├── DelimiterStrategy.java     # 전략 인터페이스
│       ├── DelimiterExtractor.java    # 커스텀 구분자 처리
│       ├── BasicDelimiterStrategy.java # 디폴트 입력 처리
│       ├── CompositeDelimiterStrategy.java # 전략 체인
│       └── DelimiterStrategyFactory.java   # 전략 생성
├── output/
│   └── OutputDevice.java          # 출력 처리
├── parsing/
│   ├── InputParser.java               # 파싱 및 연산
│   ├── ParseContext.java              # 파싱 컨텍스트
│   ├── InputRecord.java               # 입력 레코드
│   ├── RegexRecord.java               # 정규식 레코드
│   └── RegexFactory.java              # 정규식 생성
├── validation/
    ├── NumberValidator.java           # 숫자 검증
    └── NumberParser.java              # 숫자 변환
```
