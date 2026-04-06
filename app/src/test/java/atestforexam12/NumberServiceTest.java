package atestforexam12;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Number Reversal and Comparison Tests")
class NumberServiceTest {

    NumberService service = new NumberService();

    @Test
    @DisplayName("Should return TRUE when original is greater (e.g., 120 > 021)")
    void testOriginalIsGreater() {
        assertTrue(service.isOriginalGreater(120), "120 should be greater than 021");
    }

    @Test
    @DisplayName("Should return FALSE when reverse is greater (e.g., 123 < 321)")
    void testReverseIsGreater() {
        assertFalse(service.isOriginalGreater(123), "123 is not greater than 321");
    }

    @ParameterizedTest
    @CsvSource({
        "123, 321",
        "50, 5",
        "100, 1",
        "9, 9"
    })
    @DisplayName("Verify Reverse Logic")
    void testReverseCalculation(int input, int expectedReverse) {
        assertEquals(expectedReverse, service.reverseNumber(input));
    }

    @Test
    @Tag("Boundary")
    @DisplayName("Should throw exception for more than 5 digits")
    void testDigitLimit() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.isOriginalGreater(123456);
        });
    }
}