# 문자열 덧셈 계산기

## 구현할 기능 목록

### 1. 입력 처리
- 사용자에게 "덧셈할 문자열을 입력해 주세요." 문구 출력
- Console.readLine()으로 문자열 입력 받기
- 빈 문자열이나 null 입력 시 0 반환

### 2. 헤더 파싱 (커스텀 구분자 추출)
- "//" 로 시작하지 않으면 커스텀 구분자 없음으로 처리
- "//" 로 시작하면 그 뒤부터 "\\n" 까지를 커스텀 구분자로 추출
- 여러 개의 커스텀 구분자 헤더를 연속으로 파싱 (while 루프)
- 구분자가 비어있으면 예외 발생
- "\\n" 이 없으면 예외 발생

### 3. 구분자 집합 구성
- 기본 구분자 "," 와 ":" 를 항상 포함
- 헤더에서 추출한 커스텀 구분자들을 추가
- 최종 구분자 Set 생성

### 4. 문자열 토큰 분리
- 정규식 패턴 생성 시 긴 구분자부터 정렬 (길이 내림차순)
- Pattern.quote()로 각 구분자를 이스케이프 처리
- split(regex, -1)로 문자열 분리해서 Token 생성
- 빈 문자열이면 빈 배열로 Token 생성

### 5. 토큰을 숫자로 변환 및 검증
- 각 토큰을 PositiveInteger 객체로 변환
- 토큰이 null이거나 빈 값이면 예외 발생
- 숫자 형식이 아니면 예외 발생
- 음수이면 예외 발생
- 변환된 숫자들을 double 타입으로 저장 (ConvertedNumberList)

### 6. 합계 계산
- 모든 숫자를 더해서 합계 계산
- Result 객체에 double 값으로 저장

### 7. 결과 출력
- Result를 정수로 변환 (getIntValue)
- "결과 : {숫자}" 형식으로 출력

---

## 설계 구조

### AppConfig (현재 사용 중인 정책)
- HeaderParsingPolicy → **MultiCharacterPolicy** (여러 글자 구분자 허용)
- ScanningPolicy → **RegexScanningPolicy** (정규식 기반)
- ConversionPolicy → **PositiveIntegerPolicy** (양의 정수만)
- Operator → **SumOperator** (덧셈)
- ResultFormatter → **IntegerResultFormatter** (정수 출력)

### 확장을 위해 구현해둔 정책들
나중에 요구사항이 바뀌면 AppConfig에서 교체 가능:
- **SingleCharacterPolicy**: 단일 문자 구분자만 허용하도록 제한
- **PositiveFloatPolicy**: 양의 실수 입력 허용 (PositiveFloat 값 객체 포함)
- **FloatResultFormatter**: 소수점 형태로 결과 출력

### CalculatorPipeline (처리 흐름)
1. 빈 입력 체크
2. 헤더 파싱 → ParsedHeader
3. 토큰 스캔 → Token
4. 숫자 변환 → ConvertedNumberList
5. 합계 계산 → Result

---
