import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Vector;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class LZWTest {

    static List<String> texts() {
        return Texts.withEmpty(300);
    }

    @ParameterizedTest
    @MethodSource("texts")
    void decompressGivesBackTheText(String text) {
        assertEquals(text, LZW_GUI.decompress(LZW_GUI.compress(text)));
    }

    @Test
    void matchesTheClassicExample() {
        List<Integer> expected = List.of(84, 79, 66, 69, 79, 82, 78, 79, 84, 256, 258, 260, 265, 259, 261, 263);
        assertEquals(new Vector<>(expected), LZW_GUI.compress("TOBEORNOTTOBEORTOBEORNOT"));
    }

    @Test
    void rejectsCharactersOutsideTheDictionary() {
        assertThrows(IllegalArgumentException.class, () -> LZW_GUI.compress("π"));
    }
}
