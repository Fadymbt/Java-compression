import java.util.Vector;

public class node {
    private node left;
    private node right;
    private int frequency;
    private String code;
    private char myChar; // the character of a leaf
    private Vector<String> v = new Vector<>();
    private Vector<Character> chars = new Vector<>();

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public node getLeft() {
        return left;
    }

    public void setLeft(node left) {
        this.left = left;
    }

    public node getRight() {
        return right;
    }

    public void setRight(node right) {
        this.right = right;
    }

    public int getFrequency() {
        return frequency;
    }

    public void setFrequency(int frequency) {
        this.frequency = frequency;
    }

    node(int f, node l, node r){
        left = l;
        right = r;
        frequency = f;
    }

    node(int f, char c){
        this(f, null, null);
        myChar = c;
    }

    public void postorder(node root){
        if(root !=null){
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.frequency+" "+root.code+" ");
        }

    }

    public void addNodeCode(node root){
       if(root.getLeft() !=null){
           root.getLeft().setCode(root.getCode()+"1");
           addNodeCode(root.getLeft());
       }
       if(root.getRight() !=null){
            root.getRight().setCode(root.getCode()+"0");
           addNodeCode(root.getRight());
       }
    }

    public void printLeaves(node root){
        if(root != null){
            if(root.getRight() == null && root.getLeft() == null){
                v.add(root.getCode());
                chars.add(root.myChar);
            }
            printLeaves(root.left);
            printLeaves(root.right);
        }

    }

    public Vector<String> getV(){
        return v;
    }

    public Vector<Character> getChars(){
        return chars;
    }

}
