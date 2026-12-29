import java.util.ArrayList;

public class Tags {

    // Marks a tag with no next character (the match ran to the end of the text).
    // It is not a space, so the text itself may contain spaces.
    public static final char NO_CHAR = '\0';

    private int pointer;
    private int length;
    private char next_char;

    public int getPointer() {
        return pointer;
    }

    public void setPointer(int pointer) {
        this.pointer = pointer;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public char getNext_char() {
        return next_char;
    }

    public void setNext_char(char next_char) {
        this.next_char = next_char;
    }

    public static ArrayList<Tags> compress(String text) {
        ArrayList<Tags> tags = new ArrayList<Tags>();
        int CountRepeated = 0;
        for (int i = 0; i < text.length(); i++) {
            Tags tag = new Tags();
            int j;

            if (i == 0) {
                tag.setPointer(0);
                tag.setLength(0);
                tag.setNext_char(text.charAt(0));
                tags.add(tag);
            } else {
                int temp = i;
                for (j = CountRepeated; j < i; j++) {
                    if (text.charAt(i) == text.charAt(j) && i >= text.length() - 1) {
                        CountRepeated++;
                        break;
                    }
                    if (text.charAt(i) == text.charAt(j) && i < text.length() - 1) {
                        CountRepeated++;
                        i++;
                        continue;
                    }
                    if (text.charAt(i) != text.charAt(j) && CountRepeated != 0) {
                        break;
                    } else if (text.charAt(i) != text.charAt(j) && CountRepeated == 0) {
                        continue;
                    }
                }
                tag.setPointer(i - j);
                tag.setLength(CountRepeated);
                if (text.length() - temp == tag.getLength()) {
                    tag.setNext_char(NO_CHAR);
                } else {
                    tag.setNext_char(text.charAt(i));
                }
                tags.add(tag);
                CountRepeated = 0;
            }
        }
        return tags;
    }

    public static ArrayList<Character> decompress(ArrayList<Tags> tags) {
        ArrayList<Character> text = new ArrayList<Character>();
        int CountRepeated = 0;
        for (int i = 0; i < tags.size(); i++) {
            Tags tag = tags.get(i);

            if (tag.getPointer() == 0) {
                text.add(tag.getNext_char());
            } else {
                CountRepeated = tag.getLength();
                int j = tag.getPointer();
                while (CountRepeated > 0) {
                    text.add(text.get(text.size() - j));
                    CountRepeated--;
                }
                if (tag.getNext_char() != NO_CHAR) {
                    text.add(tag.getNext_char());
                }
            }
        }
        return text;
    }
}
