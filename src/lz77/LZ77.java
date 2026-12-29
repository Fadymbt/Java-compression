import javax.swing.*;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class LZ77 {

    public static void main(String[] args) {
        String text;

        while (true) {
            text = JOptionPane.showInputDialog("Please enter a text:");
            if (text == null) {
                return; // the dialog was cancelled
            }
            if (text.isEmpty()) {
                JOptionPane.showMessageDialog(null, "You have to enter a text");
            } else {
                break;
            }
        }

        String destinationPath = "tags.txt";
        ArrayList<Tags> tags;

        Tags temp = new Tags();
        tags = temp.compress(text);

        List<String> lines = new ArrayList<>();
        for (int i = 0; i < tags.size(); i++) {
            String line = "<" + tags.get(i).getPointer() + "," + tags.get(i).getLength() + "," + (tags.get(i).getNext_char() == Tags.NO_CHAR ? "" : tags.get(i).getNext_char()) + ">";
            lines.add(line);
        }

        try {
            Files.write(Paths.get(destinationPath), lines, Charset.defaultCharset());
        } catch (IOException e) {
            e.printStackTrace();
        }

        ArrayList<Character> decompressedText = temp.decompress(tags);
        for (int i = 0; i < decompressedText.size(); i++) {
            System.out.print(decompressedText.get(i));
        }
    }
}
