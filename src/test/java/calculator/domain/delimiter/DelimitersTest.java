package calculator.domain.delimiter;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.domain.delimiter.Delimiter;
import calculator.domain.delimiter.Delimiters;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class DelimitersTest {

    @Nested
    class DefaultDelimiters {

        @Test
        void 기본_구분자로_분리한다() {
            // Arrange
            Delimiter comma = new Delimiter(",");
            Delimiter colon = new Delimiter(":");
            Delimiters delimiters = new Delimiters(new Delimiter[]{comma, colon});

            // Act
            String[] tokens = delimiters.splitBody("1,2:3");

            // Assert
            assertThat(tokens).containsExactly("1", "2", "3");
        }
    }

    @Nested
    class RegexSpecialDelimiters {

        @Test
        void 파이프와_별표도_구분자로_동작한다() {
            // Arrange
            Delimiter pipe = new Delimiter("|");
            Delimiter star = new Delimiter("*");
            Delimiters ds = new Delimiters(new Delimiter[]{pipe, star});

            // Act
            String[] tokens = ds.splitBody("1|2*3");

            // Assert
            assertThat(tokens).containsExactly("1", "2", "3");
        }

        @Test
        void 여러_정규식_특수문자도_리터럴로_처리된다() {
            // Arrange
            Delimiters ds = new Delimiters(new Delimiter[]{
                    new Delimiter("."),
                    new Delimiter("$"),
                    new Delimiter("+"),
                    new Delimiter("?")
            });

            // Act
            String[] tokens = ds.splitBody("1.2$3+4?5");

            // Assert
            assertThat(tokens).containsExactly("1", "2", "3", "4", "5");
        }
    }

    @Nested
    class OtherDelimiters {

        @Test
        void 공백문자도_구분자로_동작한다() {
            // Arrange
            Delimiter space = new Delimiter(" ");
            Delimiters ds = new Delimiters(new Delimiter[]{space});

            // Act
            String[] tokens = ds.splitBody("가 나 다");

            // Assert
            assertThat(tokens).containsExactly("가", "나", "다");
        }
    }
}
