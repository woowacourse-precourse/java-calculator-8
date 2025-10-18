# java-calculator-precourse

## 기능 목록

### 1) 흐름 제어 (Controller)

- 입력 -> 계산 -> 출력 순서로 흐름 제어

### 2) 입력 (View)

- 입력 안내 메시지 출력
- 문자열 입력 받기
- 예외 발생 시, IllegalArgumentException 발생

### 3) 계산 (Service)

- 커스텀 구분자 추출 (있을 경우)
- 구분자 기준 문자열 분리
- 분리된 문자열 정수로 변환
- 변환된 숫자 합계 계산
- 계산 과정에서 숫자가 아닌 값 발견 시, IllegalArgumentException 발생

### 4) 출력 (View)

- 계산 결과 형식에 맞게 출력