import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Vector;
import java.util.Scanner;
import java.io.File;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LZW_GUI extends JFrame {
    JTextField data = new JTextField(75);
    JButton compressButton = new JButton("Compress");
    JTextField tags = new JTextField(75);
    JButton decompressButton = new JButton("Decompress");
    JLabel EnterTextLabel = new JLabel("Enter you text here: ");
    JLabel TagsLabel = new JLabel("Decompressed text: ");

    public static Vector<Integer> compress(String data){

        Vector<String> CompressionDictionary = new Vector<>();
        Vector<Integer> compressedData = new Vector<>();

        for(int i = 0; i < 256; i++){ // the dictionary starts with the 256 single characters (ASCII and Latin-1)
            CompressionDictionary.add(i,Character.toString((char)i));
        }

        for(int j = 0; j < data.length(); j++){
            if(data.charAt(j) > 255){
                throw new IllegalArgumentException("Only characters 0-255 are supported: " + data.charAt(j));
            }
        }

        int counter;
        int i = 0;
        outerLoop:
        while(i < data.length()){
            counter = i + 1;
            while(true){
                if(CompressionDictionary.contains(data.substring(i,counter))){
                    counter++;
                    if (counter > data.length()) {
                        compressedData.add(CompressionDictionary.indexOf(data.substring(i,counter-1)));
                        break outerLoop;
                    }
                } else {
                    CompressionDictionary.add(data.substring(i,counter));
                    compressedData.add(CompressionDictionary.indexOf(data.substring(i,counter-1)));
                    i += data.substring(i,counter).length() - 1;
                    break;
                }
            }
        }
        return compressedData;
    }

    public static String decompress(Vector<Integer> tags){
        Vector<String> CompressionDictionary = new Vector<>();
        String decompressedData = "";
        String tempData = "";
        String previous;

        for (int i = 0; i < 256; i++) {
            CompressionDictionary.add(i, Character.toString((char) i));
        }
        if (tags.isEmpty()) {
            return decompressedData;
        }
        previous = CompressionDictionary.elementAt(tags.elementAt(0));
        decompressedData +=previous;
        for (int i = 1; i < tags.size(); i++) {
            if (tags.elementAt(i) < CompressionDictionary.size()) {
                tempData = CompressionDictionary.elementAt(tags.elementAt(i));
            } else {
                tempData = previous + previous.substring(0, 1);
            }
            previous += tempData.substring(0, 1);
            CompressionDictionary.add(previous);
            decompressedData += tempData;
            previous = tempData;
        }
        return decompressedData;
    }

    public LZW_GUI(){
        setTitle("LZW Compression");
        setSize(1000,180);
        getContentPane().setLayout(new FlowLayout());

        getContentPane().add(EnterTextLabel);
        getContentPane().add(data);
        getContentPane().add(TagsLabel);
        getContentPane().add(tags);
        getContentPane().add(compressButton);
        getContentPane().add(decompressButton);

        compressButton.addActionListener(new GUI_ACTION());
        decompressButton.addActionListener(new GUI_ACTION());
        data.addActionListener(new GUI_ACTION());

    }
    private class GUI_ACTION implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            Object buttonPressed = e.getSource();
            String OriginalText = data.getText();
            File text = new File("text.txt");
            File tagsFile = new File("tags.txt");
            String temp = "";
            if(buttonPressed.equals(compressButton)){
                Vector<Integer> compressedData = new Vector<>();


                PrintWriter pw = null;

                try {
                    pw = new PrintWriter(text);
                } catch (FileNotFoundException E) {
                    E.printStackTrace();
                }
                pw.println(OriginalText);
                pw.close();

                compressedData = compress(OriginalText);
                try {
                    pw = new PrintWriter(tagsFile);
                } catch (FileNotFoundException E) {
                    E.printStackTrace();
                }
                for(int i = 0; i < compressedData.size(); i++){
                    pw.println(compressedData.elementAt(i));
                }
                pw.close();

                for(int i = 0; i < compressedData.size(); i++){
                    temp += compressedData.elementAt(i).toString()+"  ";
                }
                tags.setText(temp);

            }
            if(buttonPressed.equals(decompressButton)){

                Vector<Integer> DataToDecompress = new Vector<>();
                Scanner input = null;
                try {
                    input = new Scanner(tagsFile);
                } catch (FileNotFoundException E) {
                    E.printStackTrace();
                }
                while(input.hasNextInt()){
                    DataToDecompress.add(input.nextInt());
                }
                String newDecompressedData = decompress(DataToDecompress);
                tags.setText(newDecompressedData);


            }
        }
    }
}


