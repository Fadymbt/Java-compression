import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class LZ77Test {

    static List<String> texts() {
        return Texts.all(300);
    }

    private static String roundTrip(String text) {
        StringBuilder s = new StringBuilder();
        for (char c : Tags.decompress(Tags.compress(text))) {
            s.append(c);
        }
        return s.toString();
    }

    private static String tags(String text) {
        StringBuilder s = new StringBuilder();
        for (Tags t : Tags.compress(text)) {
            s.append("<").append(t.getPointer()).append(",").append(t.getLength()).append(",")
                    .append(t.getNext_char() == Tags.NO_CHAR ? "" : t.getNext_char()).append(">");
        }
        return s.toString();
    }

    @ParameterizedTest
    @MethodSource("texts")
    void decompressGivesBackTheText(String text) {
        assertEquals(text, roundTrip(text));
    }

    @Test
    void copiesEarlierText() {
        assertEquals("<0,0,a><0,0,b><0,0,r><3,1,c><5,1,d><7,4,>", tags("abracadabra"));
    }

    @Test
    void copiesCanOverlap() {
        assertEquals("<0,0,a><1,7,>", tags("aaaaaaaa"));
    }

    @Test
    void keepsSpaces() {
        assertEquals("aa b", roundTrip("aa b"));
        assertEquals(new ArrayList<>(List.of('a', 'a', ' ', 'b')), Tags.decompress(Tags.compress("aa b")));
    }
}
