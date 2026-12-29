import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

// The tag is a double, so only texts of up to about 15 characters fit in its precision.
class ArithmeticTest {

    static List<String> texts() {
        return Texts.withEmpty(15).stream().filter(s -> s.length() <= 15).toList();
    }

    @ParameterizedTest
    @MethodSource("texts")
    void decompressGivesBackTheText(String text) {
        Arithmetic.compress(text);
        assertEquals(text, Arithmetic.decompress());
    }

    @Test
    void picksTheShortestTag() {
        // a = [0, 0.5), b = [0.5, 1): "ab" is [0.25, 0.5), and 0.3 is the shortest number in it
        assertEquals(0.3, Arithmetic.compress("ab"));
    }
}
