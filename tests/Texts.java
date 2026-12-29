import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// Texts used by the round-trip tests.
class Texts {
    static List<String> all(int maxRandomLength) {
        List<String> texts = new ArrayList<>(List.of(
                "a", "aaaaaaaa", "ab", "ABRACADABRA", "TOBEORNOTTOBEORTOBEORNOT",
                "hello world hello world", "aa b", "café au lait", "abcabcabcabcabcabc"));
        Random random = new Random(42);
        for (int t = 0; t < 200; t++) {
            String alphabet = t % 3 == 0 ? "ab" : t % 3 == 1 ? "abcd " : "abcdefghij .,";
            int length = 1 + random.nextInt(maxRandomLength);
            StringBuilder s = new StringBuilder();
            for (int i = 0; i < length; i++) {
                s.append(alphabet.charAt(random.nextInt(alphabet.length())));
            }
            texts.add(s.toString());
        }
        return texts;
    }

    static List<String> withEmpty(int maxRandomLength) {
        List<String> texts = all(maxRandomLength);
        texts.add(0, "");
        return texts;
    }
}
