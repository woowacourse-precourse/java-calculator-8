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

## 확장 기능 (자율 구현)

### 1. 파일 입력 지원

실제 사용 환경에서는 대량의 데이터 입력이 필요한 경우가 많을 것 같아 파일 입력을 구현해보았습니다.

**CSV 파일**

```
입력: numbers.csv
출력: 결과 : 10
```

**JSON 파일**

```
입력: numbers.json
출력: 결과 : 15
```

### 2. JSON 직접 입력 지원

API 통신 등을 고려하여 JSON 형식의 직접 입력을 지원합니다.

```
입력: {"regex": ",|:", "numbers": "1,2:3"}
출력: 결과 : 6
```

### 3. 다양한 연산자 지원

메타데이터 구문을 통해 덧셈 외 다른 사칙연산도 수행 가능합니다.

```
입력: 1,2,3 ;meta(op=-)
출력: 결과 : -4

입력: 2,3,4 ;meta(op=*)
출력: 결과 : 24
```

### 4. 출력 포맷 선택

API 응답 형식 등을 고려하여 다양한 출력 포맷을 지원합니다.

```
입력: 1,2,3 ;meta(format=json)
출력: { "결과": 6 }
```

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

### 확장 기능

**CSV 파일**

```
덧셈할 문자열을 입력해 주세요.
numbers.csv
결과 : 10
```

**JSON 입력**

```
덧셈할 문자열을 입력해 주세요.
{"regex": ",|:", "numbers": "1,2:3"}
결과 : 6
```

**메타데이터 활용**

```
덧셈할 문자열을 입력해 주세요.
numbers.csv ;meta(op=-, format=json)
{ "결과": -8 }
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
- `JsonDelimiterStrategy`: JSON 직접 입력 처리
- `CsvDelimiterStrategy`: CSV 파일 처리
- `JsonFileDelimiterStrategy`: JSON 파일 처리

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
- 결과 출력 (포맷터 선택)

**ResultFormatter 구현체**

- `PlainTextFormatter`: 기본 출력 형식 (`결과 : 6`)
- `JsonResultFormatter`: JSON 출력 형식 (`{ "결과": 6 }`)

**FormatterRegistry**

- 메타데이터의 format 값에 따라 적절한 포맷터 선택
- 지원하지 않는 포맷은 기본 포맷으로 fallback

### 6. 메타데이터

**MetadataExtractor**

- 입력 문자열 끝의 `;meta(...)` 구문 추출
- 연산자(`op`)와 출력 형식(`format`) 파싱
- 메타데이터 제거 후 원본 문자열 반환

### 7. 유틸리티

**FileLoader**

- 클래스패스 또는 파일 시스템에서 파일 읽기
- CSV 및 JSON 파일 로드

---

## 설계 특징

### 1. 확장 가능한 입력 처리

**Strategy 패턴 적용**

- 입력 형식마다 독립적인 전략 객체 구현
- 새로운 입력 형식 추가 시 기존 코드 수정 불필요
- DelimiterStrategy 인터페이스 구현 후 Factory에 등록

**Chain of Responsibility 패턴**

- CompositeDelimiterStrategy가 등록된 전략들을 순차 탐색
- 첫 번째 매칭되는 전략으로 처리
- 전략 추가/제거가 용이

### 2. 메타데이터 기반 동적 제어

**입력 문자열 내에서 동작 제어**

- `;meta(op=연산자, format=포맷)` 구문으로 동작 지정
- 입력 확장성과 동작 유연성을 동시에 확보
- 복합 입력 지원 (예: `numbers.csv ;meta(op=*, format=json)`)

**처리 순서 명확화**

1. 메타데이터 추출 및 제거
2. 구분자 전략 선택
3. 숫자 파싱 및 연산
4. 포맷터 선택 및 출력

### 3. 확장 가능한 출력 처리

**Factory + Registry 패턴**

- ResultFormatter 인터페이스로 출력 형식 추상화
- FormatterRegistry가 메타데이터 기반으로 포맷터 선택
- 새로운 출력 형식 추가 시 구현체만 작성하면 자동 등록

### 4. 객체 생성 유연성

**ParseContext 오버로딩 생성자**

- (InputRecord)
- (InputRecord, InputMetadata)
- (InputRecord, RegexRecord)
- (InputRecord, RegexRecord, InputMetadata)

다양한 조합으로 컨텍스트 생성 가능, 타입 확장 불필요

### 5. 예외 처리 명확화

**검증 로직 분리**

- NumberValidator: 값 검증 (음수, null/빈 문자열)
- NumberParser: 형식 변환 및 검증 실행
- 예외 메시지에 구체적인 원인 포함

---

## 확장 예시

### 새로운 입력 형식 추가 (XML)

1. DelimiterStrategy 구현

```java
public class XmlDelimiterStrategy implements DelimiterStrategy {
    @Override
    public boolean hasCustomDelimiter(String input) {
        return input.endsWith(".xml");
    }

    @Override
    public ParseContext parse(String input) {
        // XML 파싱 로직
    }
}
```

2. Factory에 등록

```java
public static List<DelimiterStrategy> defaultStrategies() {
    return List.of(
            new DelimiterExtractor(),
            new JsonFileDelimiterStrategy(),
            new CsvDelimiterStrategy(),
            new XmlDelimiterStrategy()  // 추가
    );
}
```

### 새로운 출력 형식 추가 (YAML)

1. ResultFormatter 구현

```java
public class YamlResultFormatter implements ResultFormatter {
    @Override
    public boolean supports(String format) {
        return "yaml".equalsIgnoreCase(format);
    }

    @Override
    public void printResult(int result) {
        System.out.println("result: " + result);
    }
}
```

2. Factory에 등록

```java
public static List<ResultFormatter> defaultFormatters() {
    return List.of(
            new PlainTextFormatter(),
            new JsonResultFormatter(),
            new YamlResultFormatter()  // 추가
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
│   ├── metadata/
│   │   ├── InputMetadata.java         # 메타데이터 모델
│   │   └── MetadataExtractor.java     # 메타데이터 추출
│   └── strategy/
│       ├── DelimiterStrategy.java     # 전략 인터페이스
│       ├── DelimiterExtractor.java    # 커스텀 구분자 처리
│       ├── JsonDelimiterStrategy.java # JSON 입력 처리
│       ├── CsvDelimiterStrategy.java  # CSV 파일 처리
│       ├── JsonFileDelimiterStrategy.java  # JSON 파일 처리
│       ├── CompositeDelimiterStrategy.java # 전략 체인
│       └── DelimiterStrategyFactory.java   # 전략 생성
├── output/
│   ├── device/
│   │   └── OutputDevice.java          # 출력 처리
│   └── formatter/
│       ├── ResultFormatter.java       # 포맷터 인터페이스
│       ├── PlainTextFormatter.java    # 기본 출력
│       ├── JsonResultFormatter.java   # JSON 출력
│       ├── FormatterRegistry.java     # 포맷터 선택
│       └── FormatterFactory.java      # 포맷터 생성
├── parsing/
│   ├── InputParser.java               # 파싱 및 연산
│   ├── ParseContext.java              # 파싱 컨텍스트
│   ├── InputRecord.java               # 입력 레코드
│   ├── RegexRecord.java               # 정규식 레코드
│   └── RegexFactory.java              # 정규식 생성
├── validation/
│   ├── NumberValidator.java           # 숫자 검증
│   └── NumberParser.java              # 숫자 변환
└── util/
    └── FileLoader.java                # 파일 로드
```
