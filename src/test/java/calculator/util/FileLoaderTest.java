package calculator.util;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class FileLoaderTest {

    @Test
    @DisplayName("클래스패스에서 리소스 파일을 읽는다")
    void 클래스패스_파일_읽기_테스트() {
        String content = FileLoader.load("numbers.csv");

        assertThat(content).isNotNull();
        assertThat(content).contains("1,2,3,4");
    }

    @Test
    @DisplayName("파일 시스템에서 파일을 읽는다")
    void 파일_시스템_읽기_테스트(@TempDir Path tempDir) throws IOException {
        // 임시 파일 생성
        Path tempFile = tempDir.resolve("test.txt");
        Files.writeString(tempFile, "Hello, World!");

        String content = FileLoader.load(tempFile.toString());

        assertThat(content).isEqualTo("Hello, World!");
    }

    @Test
    @DisplayName("존재하지 않는 파일을 읽으면 예외를 발생시킨다")
    void 존재하지_않는_파일_예외_테스트() {
        assertThatThrownBy(() -> FileLoader.load("nonexistent_file_123456.txt"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("파일을 읽을 수 없습니다");
    }

    @Test
    @DisplayName("클래스패스에 우선순위를 둔다")
    void 클래스패스_우선순위_테스트(@TempDir Path tempDir) throws IOException {
        // 파일 시스템에 같은 이름의 파일 생성
        Path tempFile = tempDir.resolve("numbers.csv");
        Files.writeString(tempFile, "100,200,300");

        // 클래스패스의 numbers.csv를 읽어야 함
        String content = FileLoader.load("numbers.csv");

        // 클래스패스의 내용이 읽혀야 함
        assertThat(content).contains("1,2,3,4");
        assertThat(content).doesNotContain("100,200,300");
    }

    @Test
    @DisplayName("UTF-8 인코딩으로 파일을 읽는다")
    void UTF8_인코딩_테스트(@TempDir Path tempDir) throws IOException {
        Path tempFile = tempDir.resolve("korean.txt");
        Files.writeString(tempFile, "안녕하세요");

        String content = FileLoader.load(tempFile.toString());

        assertThat(content).isEqualTo("안녕하세요");
    }

    @Test
    @DisplayName("여러 줄의 내용을 읽는다")
    void 여러_줄_읽기_테스트(@TempDir Path tempDir) throws IOException {
        Path tempFile = tempDir.resolve("multiline.txt");
        Files.writeString(tempFile, "Line 1\nLine 2\nLine 3");

        String content = FileLoader.load(tempFile.toString());

        assertThat(content).contains("Line 1");
        assertThat(content).contains("Line 2");
        assertThat(content).contains("Line 3");
    }

    @Test
    @DisplayName("빈 파일을 읽을 수 있다")
    void 빈_파일_읽기_테스트(@TempDir Path tempDir) throws IOException {
        Path tempFile = tempDir.resolve("empty.txt");
        Files.writeString(tempFile, "");

        String content = FileLoader.load(tempFile.toString());

        assertThat(content).isEmpty();
    }

    @Test
    @DisplayName("상대 경로로 파일을 읽을 수 있다")
    void 상대_경로_파일_읽기_테스트(@TempDir Path tempDir) throws IOException {
        Path subDir = tempDir.resolve("subdir");
        Files.createDirectories(subDir);
        Path tempFile = subDir.resolve("file.txt");
        Files.writeString(tempFile, "Relative path content");

        String content = FileLoader.load(tempFile.toString());

        assertThat(content).isEqualTo("Relative path content");
    }

    @Test
    @DisplayName("절대 경로로 파일을 읽을 수 있다")
    void 절대_경로_파일_읽기_테스트(@TempDir Path tempDir) throws IOException {
        Path tempFile = tempDir.resolve("absolute.txt");
        Files.writeString(tempFile, "Absolute path content");

        String absolutePath = tempFile.toAbsolutePath().toString();
        String content = FileLoader.load(absolutePath);

        assertThat(content).isEqualTo("Absolute path content");
    }

    @Test
    @DisplayName("특수 문자가 포함된 내용을 읽는다")
    void 특수_문자_읽기_테스트(@TempDir Path tempDir) throws IOException {
        Path tempFile = tempDir.resolve("special.txt");
        Files.writeString(tempFile, "Hello! @#$%^&*()");

        String content = FileLoader.load(tempFile.toString());

        assertThat(content).isEqualTo("Hello! @#$%^&*()");
    }

    @Test
    @DisplayName("숫자만 포함된 내용을 읽는다")
    void 숫자_내용_읽기_테스트(@TempDir Path tempDir) throws IOException {
        Path tempFile = tempDir.resolve("numbers.txt");
        Files.writeString(tempFile, "1234567890");

        String content = FileLoader.load(tempFile.toString());

        assertThat(content).isEqualTo("1234567890");
    }

    @Test
    @DisplayName("공백만 포함된 파일을 읽는다")
    void 공백_파일_읽기_테스트(@TempDir Path tempDir) throws IOException {
        Path tempFile = tempDir.resolve("whitespace.txt");
        Files.writeString(tempFile, "   ");

        String content = FileLoader.load(tempFile.toString());

        assertThat(content).isEqualTo("   ");
    }

    @Test
    @DisplayName("탭 문자가 포함된 내용을 읽는다")
    void 탭_문자_읽기_테스트(@TempDir Path tempDir) throws IOException {
        Path tempFile = tempDir.resolve("tabs.txt");
        Files.writeString(tempFile, "Col1\tCol2\tCol3");

        String content = FileLoader.load(tempFile.toString());

        assertThat(content).contains("\t");
        assertThat(content).isEqualTo("Col1\tCol2\tCol3");
    }
}
