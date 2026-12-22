import javax.swing.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.Vector;

public class Arithmetic
{
    public static int getIndex(char c, Vector<Data> v){
        int i;
        for(i = 0; i < v.size(); i++){
            if(c == v.elementAt(i).getMyChar()){
                break;
            }
        }
        return i;
    }

    public static double tagCompression(double upper, double lower){
        double d = (upper+lower)/2;
        String s = Double.toString(d);
        String lastElement = "";
        while(true){
            int i = s.length()-1;
            if(Double.parseDouble(s) > lower && Double.parseDouble(s) < upper && s.length() >= 3 && s.charAt(i)!='.'){
                lastElement = s.substring(s.length()-1, s.length());
                s = s.substring(0,s.length()-1);
                i--;
            }
            else{
                s+=lastElement;
                break;
            }

        }
        return Double.parseDouble(s);
    }

    public static double compress(String data){
        Vector<Data> myData = new Vector<>();
        Data obj;

        File table = new File("Table.txt");
        File text = new File("text.txt");
        File tagsFile = new File("tags.txt");
        PrintWriter pw = null;

        try {
            pw = new PrintWriter(text);
        } catch (FileNotFoundException E) {
            E.printStackTrace();
        }
        pw.println(data);
        pw.close();

        for(int i = 0; i < data.length();i++){
            obj = new Data();
            obj.setMyChar(data.charAt(i));
            int j;
            for(j = 0; j < myData.size();j++){
                if(obj.getMyChar() == myData.elementAt(j).getMyChar()){
                    break;
                }
            }
            if(j == myData.size()){
                myData.add(obj);
            }
        }

        for(int i = 0; i < myData.size();i++){
            double counter = 0;
            for(int j = 0; j < data.length(); j++){
                if(myData.elementAt(i).getMyChar() == data.charAt(j)){
                    counter++;
                }
            }
            myData.elementAt(i).setFreq(counter/data.length());
        }

        double temp = 0;
        for(int i = 0; i < myData.size(); i++){
            myData.elementAt(i).setLowRange(temp);
            myData.elementAt(i).setHighRange(temp+myData.elementAt(i).getFreq());
            temp = temp+myData.elementAt(i).getFreq();
        }

//        for(int i = 0; i < myData.size(); i++){
//            System.out.println(myData.elementAt(i).getMyChar()+" "+myData.elementAt(i).getFreq()+" "+myData.elementAt(i).getLowRange()+" "+myData.elementAt(i).getHighRange());
//        }

        double oldLower = 0;
        double oldHigher = 1;
        for(int i = 0; i < data.length();i++){
            double newLower;
            double newHigher;

            newLower = oldLower + (oldHigher - oldLower)*myData.elementAt(getIndex(data.charAt(i),myData)).getLowRange();
            newHigher = oldLower + (oldHigher - oldLower)*myData.elementAt(getIndex(data.charAt(i),myData)).getHighRange();

            oldLower = newLower;
            oldHigher = newHigher;
        }
//        System.out.println(oldLower+"  " + oldHigher);

        double myTag = tagCompression(oldHigher,oldLower);

        try {
            pw = new PrintWriter(tagsFile);
        } catch (FileNotFoundException E) {
            E.printStackTrace();
        }

        pw.println(data.length()+" "+myTag );

        pw.close();

        try {
            pw = new PrintWriter(table);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        for(int i = 0; i < myData.size(); i++){
            pw.println(myData.elementAt(i).getMyChar()+" "+myData.elementAt(i).getFreq()/*+" "+myData.elementAt(i).getLowRange()+" "+myData.elementAt(i).getHighRange()*/);
        }
        pw.close();



        return myTag;
    }

    public static String decompress() {
        String s = "";
        String temp = "";
        File tags = new File("tags.txt");
        File table = new File("Table.txt");
        Vector<Data> myData = new Vector<>();

        Scanner sc = null;

        try {
            sc = new Scanner(tags);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        temp = sc.nextLine();
        sc.close();
        String[] words = temp.split("\\s+");
        int count = Integer.valueOf(words[0]);
        double result = Double.parseDouble(words[1]);

        try {
            sc = new Scanner(table);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        while(sc.hasNextLine()){
            temp = sc.nextLine();
            String[] tempString = temp.split("\\s+");
            Data obj = new Data();
            obj.setMyChar(temp.charAt(0));
            obj.setFreq(Double.parseDouble(tempString[1]));
            myData.add(obj);
        }

        double temp1 = 0;
        for(int i = 0; i < myData.size(); i++){
            myData.elementAt(i).setLowRange(temp1);
            myData.elementAt(i).setHighRange(temp1+myData.elementAt(i).getFreq());
            temp1 = temp1+myData.elementAt(i).getFreq();
        }

        for(int i = 0; i < myData.size(); i++){
            System.out.println(myData.elementAt(i).getMyChar()+" "+myData.elementAt(i).getFreq()+" "+myData.elementAt(i).getLowRange()+" "+myData.elementAt(i).getHighRange());
        }

        double oldLower = 0;
        double oldHigher = 1;
        for(int i = 0; i < count;i++){
            double code = (result-oldLower)/(oldHigher-oldLower);
            int j;
            for( j= 0; j < myData.size(); j++){
                if(code < myData.elementAt(j).getHighRange() && code > myData.elementAt(j).getLowRange()){
                    break;
                }
            }
            s+=myData.elementAt(j).getMyChar();
            double newLower;
            double newHigher;

            newLower = oldLower + (oldHigher - oldLower)*myData.elementAt(j).getLowRange();
            newHigher = oldLower + (oldHigher - oldLower)*myData.elementAt(j).getHighRange();

            oldLower = newLower;
            oldHigher = newHigher;
        }

        return s;
    }

    public static void main(String[] args){
        Arithmetic_GUI gui = new Arithmetic_GUI();
        gui.setVisible(true);
        gui.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
