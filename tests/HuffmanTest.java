import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class HuffmanTest {

    static List<String> texts() {
        return Texts.withEmpty(300);
    }

    @ParameterizedTest
    @MethodSource("texts")
    void decompressGivesBackTheText(String text) {
        String bits = Huffman_GUI.compress(text);
        assertEquals(text, Huffman_GUI.decompress(bits));
    }

    @Test
    void codesAreOptimal() {
        // A=5, B=2, R=2, C=1, D=1: an optimal code needs 23 bits
        assertEquals(23, Huffman_GUI.compress("ABRACADABRA").length());
    }

    @Test
    void singleCharacterUsesOneBitEach() {
        assertEquals("000", Huffman_GUI.compress("aaa"));
    }

    @Test
    void noCodeIsThePrefixOfAnother() {
        String text = "the quick brown fox jumps over the lazy dog";
        Huffman_GUI.compress(text);
        java.util.Vector<pair> codes = new java.util.Vector<>();
        for (char c : text.toCharArray()) {
            if (Huffman_GUI.indexof(codes, c) == -1) {
                codes.add(new pair(0, c, codeOf(text, c)));
            }
        }
        for (pair a : codes) {
            for (pair b : codes) {
                if (a != b) {
                    assertFalse(b.code.startsWith(a.code), a.code + " is a prefix of " + b.code);
                }
            }
        }
    }

    // The code of one character, read back from the dictionary file that compress() writes
    private static String codeOf(String text, char c) {
        try {
            for (String line : java.nio.file.Files.readAllLines(java.nio.file.Path.of("Dictionary"))) {
                if (line.charAt(0) == c) {
                    return line.substring(1);
                }
            }
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
        throw new AssertionError("No code for " + c + " in " + text);
    }
}
