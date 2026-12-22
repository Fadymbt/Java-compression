import java.awt.event.ActionListener;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class Arithmetic_GUI extends JFrame {
    JTextField data = new JTextField(75);
    JButton compressButton = new JButton("Compress");
    JTextField tags = new JTextField(75);
    JButton decompressButton = new JButton("Decompress");
    JLabel EnterTextLabel = new JLabel("Enter you text here: ");
    JLabel TagsLabel = new JLabel("Decompressed text: ");

    public Arithmetic_GUI(){
        setTitle("Arithmetic Compression");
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


            Arithmetic myArithmetic=new Arithmetic();
            if(buttonPressed.equals(compressButton)){
                double compressedData;
                compressedData = myArithmetic.compress(OriginalText);
                tags.setText(Double.toString(compressedData));
            }
            if(buttonPressed.equals(decompressButton)){
                String tempString = myArithmetic.decompress();
                tags.setText(tempString);

            }
        }
    }
}


