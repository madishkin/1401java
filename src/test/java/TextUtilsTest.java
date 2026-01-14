import org.example.TextUtils;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TextUtilsTest {

    private final TextUtils utils = new TextUtils();

    @Test
    void length_returnsCorrectValue() {
        assertEquals(5, utils.length("Hello"));
    }

    @Test
    void toUpper_convertsText() {
        assertEquals("HELLO", utils.toUpper("hello"));
    }

    @Test
    void toLower_convertsText() {
        assertEquals("hello", utils.toLower("HELLO"));
    }

    @Test
    void isEmpty_checksCorrectly() {
        assertTrue(utils.isEmpty(""));
        assertTrue(utils.isEmpty(null));
        assertFalse(utils.isEmpty("text"));
    }

    @Test
    void nullText_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> utils.length(null));
    }
}
