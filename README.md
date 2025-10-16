# java-calculator-precourse

# 기능 목록

## 1. 입출력 상호작용 (I/O)
	- 입력 안내: "덧셈할 문자열을 입력해 주세요" 출력
	- 사용자 입력: Console.readLine()
	- 결과 출력 : '결과: [result]' 출력 

## 2. 기본 연산, 입력 문자열 처리 (parser, delimiter)
    - 빈 값/null: "" 또는 null -> result = 0
    - 기본 구분자: , 와 :으로 문자열 분리

## 3. 커스텀 구분자 (delimiter)
    - 커스텀 구분자 정의: custom[] = //와 \n 사이에 위치하는 값

## 4. 예외 처리 (validation)
	- 음수 또는 문자 입력: ```IllegalArgumentException```을 발생시킨 후 애플리케이션 종료
	cf) 입력 형식: 구분자와 양수로 구성된 문자열


# 커밋 단위
1. feat(io): implement console input prompt and result output
2. feat(parser): handle null or empty string input return 0
3. feat(delimiter): implement basic comma and colon delimiter splitting
4. feat(delimiter): support custom delimiter definition (//x\n)
5. feat(validation): throw IllegalArgumentException for negative or non-numeric input