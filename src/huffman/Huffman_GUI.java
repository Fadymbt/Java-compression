import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Vector;
import java.util.Scanner;
import java.io.File;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Huffman_GUI extends JFrame {
    JTextField data = new JTextField(75);
    JButton compressButton = new JButton("Compress");
    JTextField tags = new JTextField(75);
    JButton decompressButton = new JButton("Decompress");
    JLabel EnterTextLabel = new JLabel("Enter you text here: ");
    JLabel TagsLabel = new JLabel("Decompressed text: ");

    public static int indexof(Vector<pair> v, char c){
        int t=-1;
        for(int i = 0; i < v.size(); i++){
            pair object;
            object = v.elementAt(i);
            if( object.myChar == c){
                t=i;
            }
            else{
                continue;
            }
        }
        return t;
    }

    public static int indexof(Vector<pair> v, String  c){
        int t=-1;
        for(int i = 0; i < v.size(); i++){
            pair object;
            object = v.elementAt(i);
            if( object.code.equals(c)){
                t=i;
            }
            else{
                continue;
            }
        }
        return t;
    }

    public static String compress(String data){

        String compressedData = "";
        if(data.isEmpty()){
            return compressedData;
        }

        Vector<pair> charFreq = new Vector<>();
        int counter = 0;
        for(int i = 0; i < data.length(); i++){
            pair object = new pair();
            if(!object.contains(charFreq,data.charAt(i))){
                for(int j = i; j < data.length(); j++){
                    if(data.charAt(i) == data.charAt(j)){
                        counter++;
                    }
                    else{
                        continue;
                    }
                }
                object.freq=counter;
                object.myChar=data.charAt(i);
                charFreq.add(object);
                counter = 0;
            }
            else{
                continue;
            }
        }
        pair sortObject = new pair();
        sortObject.sort(charFreq);

        // Build the tree: keep joining the two nodes with the lowest frequencies until one is left
        Vector<node> nodes = new Vector<>();
        for (int i=0;i<charFreq.size();i++){
            nodes.add(new node(charFreq.elementAt(i).freq,charFreq.elementAt(i).myChar));
        }
        while (nodes.size() > 1){
            nodes.sort((a, b) -> a.getFrequency() - b.getFrequency());
            node temp1 = nodes.remove(0);
            node temp2 = nodes.remove(0);
            nodes.add(new node(temp1.getFrequency()+temp2.getFrequency(),temp1,temp2));
        }
        node temp1 = nodes.elementAt(0);
        temp1.setCode(charFreq.size() == 1 ? "0" : ""); // a single character still needs one bit
        temp1.addNodeCode(temp1);
        temp1.printLeaves(temp1);
        Vector<String> codeVector = temp1.getV();
        Vector<Character> charVector = temp1.getChars();
        for(int i = 0; i < codeVector.size(); i++ ){
            charFreq.elementAt(indexof(charFreq,charVector.elementAt(i))).code=codeVector.elementAt(i);
        }
        for(int i = 0; i < data.length(); i++){
            compressedData+= charFreq.elementAt(indexof(charFreq,data.charAt(i))).code;
        }
        File myDictionary = new File("Dictionary");

        PrintWriter pw = null;
        try {
            pw = new PrintWriter(myDictionary);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        for(int i = 0; i < charFreq.size(); i++){
            pw.println(charFreq.elementAt(i).myChar+charFreq.elementAt(i).code);
        }
        pw.close();
        return compressedData;
    }

    public static String decompress(String tags) {
        String text = "";
        Vector<pair> myDictionary = new Vector<>();
        File myDictionaryFile = new File("Dictionary");

        Scanner scan = null;
        try {
            scan = new Scanner(myDictionaryFile);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        while(scan.hasNextLine()){
            String s = scan.nextLine();
            pair o = new pair(0, s.charAt(0),s.substring(1,s.length()));
            myDictionary.add(o);
        }

        int counter=1;
        for (int i=0;i<tags.length();i++){
            pair o=new pair();
           while (!o.contains(myDictionary,tags.substring(i,counter))){
              counter++;


           }
           text+=myDictionary.elementAt(indexof(myDictionary,tags.substring(i,counter))).myChar;
           i=counter-1;
        }
        return text;
    }

    public Huffman_GUI(){
        setTitle("Huffman Compression");
        setSize(1000,150);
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

        public void actionPerformed(ActionEvent e) {
            Object buttonPressed = e.getSource();
            String OriginalText = data.getText();

            if(buttonPressed==compressButton){
                File text = new File("text.txt");
                File tagsFile = new File("tags.txt");

                String compressedData;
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
                pw.println(compressedData);
                pw.close();
                tags.setText(compressedData);

            }
            if(buttonPressed==decompressButton){
                File tagsFile = new File("tags.txt");

                String DataToDecompress = "";
                Scanner input = null;
                try {
                    input = new Scanner(tagsFile);
                } catch (FileNotFoundException E) {
                    E.printStackTrace();
                }

                DataToDecompress=input.nextLine();
                String newDecompressedData="";
                newDecompressedData+= decompress(DataToDecompress);
                tags.setText(newDecompressedData);
            }
        }
    }
}


