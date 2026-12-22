import java.util.Collections;
import java.util.Vector;

class pair implements Comparable<pair>{
    int freq;
    char myChar;
    String code;

    public pair(){
    }

    public pair(int f,char ch, String c){
        freq = f;
        myChar = ch;
        code = c;
    }

    public int compareTo(pair P)
    {
        return freq-P.freq;
    }

    public boolean contains(Vector<pair> v, char c){
        boolean flag = false;
        for(int i = 0; i < v.size(); i++){
            pair object;
            object = v.elementAt(i);
            if(c == object.myChar){
                return true;
            }
            else{
                continue;
            }
        }
        return flag;
    }

    public boolean contains(Vector<pair> v, String  c){
        boolean flag = false;
        for(int i = 0; i < v.size(); i++){
            pair object;
            object = v.elementAt(i);
            if(c.equals(object.code) ){
                return true;
            }
            else{
                continue;
            }
        }
        return flag;
    }

    public void sort(Vector<pair> v){
        Collections.sort(v);
    }


}