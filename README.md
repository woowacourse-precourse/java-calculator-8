# java-calculator-precourse

## 프로젝트 개요

입력받은 문자열을 구분자(`,`, `:` 또는 커스텀 구분자) 로 분리해 합계를 계산하는 컨솔 기반 프로그램입니다.
음수나 잘못된 입력이 들어올 경우 예외를 발생시하며, 빈 입력일 경우 0을 반환합니다.  
CSV 파일(`number.csv`)이나 JSON 입력 등 다양한 입력 형태를 지원합니다. 

---

## 구현 기능 목록

### 1. 프로그램 진입점

* `Application.java`

  * 전체 실행 흐름을 제어
  * `InputDevice`로부터 입력을 받고, `InputParser`를 통해 파싱 및 합산 수행
  * 결과는 `OutputDevice`를 통해 컨솔로 출력

---

### 2. 입출력(I/O)

#### `InputDevice`

* 사용자로부터 문자열 입력을 받음
* 커스텀 구분자(`//;\n1;2;3` 형태)가 포함된 입력을 감지
* 일반 입력, 커스텀 입력, JSON 입력을 구분하여 `ParseContext`로 전달

#### `OutputDevice`

* 사용자 안내 메시지 출력

  * `"덧셈할 문자열을 입력해 주세요."`
* 결과 출력

  * `"결과 : 6"`

---

### 3. 파싱 (Parsing)

#### `InputParser`

* 문자열을 주어진 정규식 구분자로 split
* 각 항목을 숫자로 변환하여 합계 계산
* 비어있는 입력 시 `0` 반환
* 연속된 구분자(`1,2,,4`) 입력 시 공백 토큰을 자동으로 필터링하여 정상 처리 (→ `7` 반환)

#### `ParseContext`

* 입력 데이터(`InputRecord`)와 정규식(`RegexRecord`)을 함께 보관하는 컨텍스트 객체
* 커스텀 구분자 또는 기본 구분자 정보를 담음

#### `RegexFactory`

* 기본 구분자(`,` 또는 `:`) 정규식 생성
* 커스텀 구분자 배열을 받아 안전하게 `Pattern.quote()`로 escape 처리하여 정규식 생성
* 여러 구분자(`",|:|;"` 등)가 함께 지정된 경우 `|` 연산자로 연결하여 동시에 인식 가능

#### `InputRecord` / `RegexRecord`

* 각각 입력 문자열과 정규식 문자열을 보관하는 불변 레코드 객체

---

### 4. 커스텀 구분자 (Delimiter)

#### `DelimiterExtractor`

* `//`로 시작하고 `\n`을 포함하는 입력(`//;\n1;2;3`)을 탐지
* 커스텀 구분자를 추출(`;`)
* 나머지 문자열(`1;2;3`)을 숫자 부분으로 분리
* `ParseContext`로 반환

#### `JsonDelimiterStrategy`

* JSON 형식 입력(`{"regex": ",|:", "numbers": "1,2:3"}`)을 처리
* `regex` 키에 여러 구분자가 지정된 경우, `|`로 구분하여 모두 인식 가능
* `numbers` 키의 문자열을 `InputRecord`로 변환 후 `ParseContext`로 반환

#### `CsvDelimiterStrategy`

* `.csv` 확장자로 끝나는 입력을 감지 (`numbers.csv`)
* 우선 클래스패스 리소스(src/main/resources)에서 파일을 읽고, 없을 경우 파일 시스템에서 검색
* 읽은 CSV 내용을 공백 제거 후 쉼표(`,`) 구분자로 파싱
* CSV 파일 내부가 단순 쉼표 구분 구조(`1,2,3,4`)인 경우 그대로 처리됨
  * `RegexFactory.getCustomRegex(",")` 사용

#### JsonFileDelimiterStrategy

* `.json` 확장자로 끝나는 입력을 감지 (`numbers.json`)
* `FileLoader`를 통해 파일 내용을 로드한 후 `JsonDelimiterStrategy`를 재사용해 파싱 처리
* 클래스패스와 파일 시스템 모두 지원

#### FileLoader

* 파일 읽기 공통 유틸 클래스
* 클래스패스 및 파일 시스템에서 파일을 읽어 문자열로 반환
* 해당 파일을 찾을 수 없을 경우 `IllegalArgumentException`발생

#### `CompositeDelimiterStrategy`

* 여러 `DelimiterStrategy`를 리스트로 관리하여 체인 형태로 실행
* 각 전략이 `hasCustomDelimiter`를 통과할 때까지 순차 탐색 후 해당 전략으로 파싱 수행
* 새로운 입력 포맷(`CSV`, `JSON` 등) 추가 시, 새로운 전략 클래스를 생성하여 리스트에 추가만 하면 자동으로 적용

#### `DelimiterStrategyFactory`

* 기본 구분자 전략들을 중앙에서 관리 (`DelimiterExtractor`, `JsonDelimiterStrategy` 등)
* `defaultStrategies()`를 통해 기본 전략 리스트를 생성 및 반환

---

### 5. 숫자 처리 (Parsing & Validation)

#### `NumberParser`

* 문자열을 정수로 변환
* 변환된 숫자를 `NumberValidator`로 검증
* 유효하지 않은 숫자일 경우 `IllegalArgumentException` 발생

#### `NumberValidator`

* **빈 문자열** 또는 **null** 입력 시 예외 발생
* **음수** 입력 시 예외 발생

---

### 6. 예외 처리

* 잘못된 숫자 형식 → `"유효하지 않은 숫자입니다: ..."`
* 빈 입력 → `0` 반환
* 음수 입력 → `"음수는 입력할 수 없습니다: ..."`
* 존재하지 않는 CSV 파일 입력 → `"파일을 읽을 수 없습니다: ..."`
* 존재하지 않는 JSON 파일 입력 → `"파일을 읽을 수 없습니다: ..."`

---

### 7. 메타데이터 (Metadata)

* 입력 문자열 끝에 `;meta(...)` 구문을 추가하면, 연산자(`op`)나 출력 형식(`format`)을 지정할 수 있습니다.  
* 이를 통해 동일한 입력 구조를 유지하면서도 다양한 연산 및 출력 포맷을 동적으로 제어할 수 있습니다.

#### 문법
```md
<입력 문자열> ;meta(op=<연산자>, format=<출력형식>)
```

#### 지원 항목
| 키 | 설명 | 기본값 | 예시 |
|----|------|---------|------|
| `op` | 연산자 (`+`, `-`, `*`, `/`) | `+` | `;meta(op=-)` |
| `format` | 출력 형식 (`default`, `json` 등) | `default` | `;meta(format=json)` |

#### 동작 예시
| 입력 | 결과 |
|------|------|
| `1,2,3` | `결과 : 6` |
| `1,2,3 ;meta(op=-)` | `결과 : -4` |
| `2,3,4 ;meta(op=*)` | `결과 : 24` |
| `8,2,2 ;meta(op=/)` | `결과 : 2` |
| `numbers.csv ;meta(op=-, format=json)` | `{ "결과": -8 }` |

#### 내부 동작 방식
1. **`MetadataExtractor`**
  - 입력 문자열 끝의 `;meta(...)`를 정규식으로 감지하고 `InputMetadata`로 변환
  - `op`, `format` 키를 파싱하며 누락된 경우 기본값(`+`, `default`) 적용
  - 원본 입력에서 메타데이터를 제거하여 다음 파서 단계로 전달
2. **`InputDevice`**
  - `MetadataExtractor`를 통해 `InputMetadata`를 추출하고,  
    `ParseContext`에 함께 주입하여 전체 파이프라인으로 전달
3. **`InputParser`**
  - `InputMetadata.operator` 값을 기반으로 사칙연산 수행 (`+`, `-`, `*`, `/`)
4. **`OutputDevice`**
  - `InputMetadata.format` 값(`default`, `json`, …)에 따라 다른 `ResultFormatter`를 실행

---

### 8. 출력 포맷터 (Formatter)

#### `PlainTextFormatter`
- 기본 포맷(`default`) 혹은 포맷 미지정 시 사용
- 출력 예시: `결과 : 6`

#### `JsonResultFormatter`
- JSON 포맷(`format=json`) 지정 시 사용
- 출력 예시: `{ "결과": 6 }`

#### `FormatterRegistry`
- 등록된 포맷터 목록에서 `supports(format)`이 참인 구현체를 선택
- 신규 포맷터를 추가하려면 `ResultFormatter`를 구현하고  
  `FormatterFactory.defaultFormatters()`에 등록만 하면 자동 반영됩니다!

## 실행 예시

```md
덧셈할 문자열을 입력해 주세요.  
1,2:3  
결과 : 6  
```

```md
덧셈할 문자열을 입력해 주세요.
1,2,,4
결과 : 7
```

```md
덧셈할 문자열을 입력해 주세요.
//;\n1;2;3
결과 : 6
```

```md
덧셈할 문자열을 입력해 주세요.
{"regex": ",|:", "numbers": "1,2:3"}
결과 : 6
```

```md
덧셈할 문자열을 입력해 주세요.
numbers.csv
결과 : 10
```

```md
덧셈할 문자열을 입력해 주세요.
1,-2,3
Exception in thread "main" java.lang.IllegalArgumentException: 음수는 입력할 수 없습니다: -2
```
```md
덧셈할 문자열을 입력해 주세요.
numbers.json
결과 : 15
```

```md
덧셈할 문자열을 입력해 주세요.
1,2,3 ;meta(op=-)
결과 : -4
```

```md
덧셈할 문자열을 입력해 주세요.
numbers.csv ;meta(op=-, format=json)
{ "결과": -8 }
```