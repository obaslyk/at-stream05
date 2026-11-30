package example;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

public class AssertionsExampleTests {


    @Test
    void testStringAssertions() {
        // Тестовые данные:
        String actual = "Hello World";
        String expected = "Hello World";
        String emptyString = "";

        // 1. Проверяет, что строка actual полностью совпадает с expected
        assertThat(actual).isEqualTo(expected);

        // 2. Проверяет, что строка actual НЕ равна строке "Goodbye"
        assertThat(actual).isNotEqualTo("Goodbye");

        // 3. Проверяет, что внутри строки actual есть подстрока "World"
        assertThat(actual).contains("World");

        // 4. Проверяет, что внутри строки actual НЕТ подстроки "Error"
        assertThat(actual).doesNotContain("Error");

        // 5. Проверяет, что строка начинается с заглавной латинской буквы (регулярное выражение)
        assertThat(actual).matches("^[A-Z].*");

        // 6. Проверяет, что строка пустая (ее длина равна 0)
        assertThat(emptyString).isEmpty();

        // 7. Проверяет, что строка состоит ТОЛЬКО из цифр (регулярное выражение \d+)
        assertThat("12345").matches("\\d+");

        // 8. Проверяет, что строка actual начинается именно с подстроки "Hello"
        assertThat(actual).startsWith("Hello");
    }

    @Test
    void testNumberAssertions() {
        // Тестовое число:
        int actual = 5;

        // 1. Проверяет, что число равно 5
        assertThat(actual).isEqualTo(5);

        // 2. Проверяет, что число НЕ равно 10
        assertThat(actual).isNotEqualTo(10);

        // 3. Проверяет, что число больше или равно 5
        assertThat(actual).isGreaterThanOrEqualTo(5);

        // 4. Проверяет, что число меньше или равно 10
        assertThat(actual).isLessThanOrEqualTo(10);

        // 5. Проверяет, что число нечетное (для четного используйте isEven())
        assertThat(actual).isOdd();

        // 6. Проверяет, что число находится в диапазоне от 1 до 10 включительно
        assertThat(actual).isBetween(1, 10);

        // 7. Проверяет, что число удовлетворяет заданному условию (лямбда-выражению).
        // Здесь: n > 0 (число должно быть положительным)
        assertThat(actual).matches(n -> n > 0);

        // 8. Проверяет, что число не равно нулю
        assertThat(actual).isNotZero();
    }

    @Test
    void testCollectionAssertions() {
        // Тестовый список: 4 элемента
        List<String> actualList = Arrays.asList("Apple", "Banana", "Cherry", "Date");

        // 1. Проверяет, что список не пустой (в нем есть хотя бы один элемент)
        assertThat(actualList).isNotEmpty();

        // 2. Проверяет, что размер списка равен 4
        assertThat(actualList).hasSize(4);

        // 3. Проверяет, что размер списка НЕ равен 10
        assertThat(actualList).size().isNotEqualTo(10);

        // 4. Проверяет, что размер списка строго больше 3
        assertThat(actualList).hasSizeGreaterThan(3);

        // 5. Проверяет, что размер списка больше или равен 4
        assertThat(actualList).hasSizeGreaterThanOrEqualTo(4);

        // 6. Проверяет, что размер списка строго меньше 10
        assertThat(actualList).hasSizeLessThan(10);

        // 7. Проверяет, что размер списка меньше или равен 5
        assertThat(actualList).hasSizeLessThanOrEqualTo(5);

        // 8. Проверяет, что список содержит элемент "Apple"
        assertThat(actualList).contains("Apple");

        // 9. Проверяет, что в списке есть подпоследовательность элементов:
        // "Banana" идет перед "Cherry" (порядок важен)
        assertThat(actualList).containsSubsequence("Banana", "Cherry");

        // 10. Проверяет, что ХОТЯ БЫ ОДИН элемент начинается с буквы "A"
        assertThat(actualList).anyMatch(s -> s.startsWith("A"));

        // 11. Проверяет, что ВСЕ элементы имеют длину больше 3 символов
        assertThat(actualList).allMatch(s -> s.length() > 3);

        // 12. Проверяет, что все элементы в списке являются строками (тип String)
        assertThat(actualList).hasOnlyElementsOfType(String.class);
    }
}

