public class StartWith{
    static class Node {
        Node childrean[]= new Node[26];
        boolean eow= false;
        Node(){
            for(int i= 0; i< 26; i++){
                childrean[i]= null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String str){
        Node curr = root;
        for(int i= 0; i< str.length(); i++){
            int idx= str.charAt(i)-'a';
            if(curr.childrean[idx]==null){
                curr.childrean[idx]= new Node();
            }
            curr= curr.childrean[idx];
        }
        curr.eow = true;
    }

    public static boolean startWith(String prefix){
        Node curr= root;
        for(int i= 0; i< prefix.length(); i++){
            int idx= prefix.charAt(i)-'a';
            if(curr.childrean[idx]==null) return false;
            curr= curr.childrean[idx];
        }
        return true;
    }

    public static void main(String args[]){
        String words[]= {"apple","app","mango","man","woman"};
        String prefix1="app";
        String prefix2= "moon";
        for(int i= 0; i< words.length; i++){
            String str = words[i];
            insert(str);
        }
        System.out.println(startWith(prefix1));
        System.out.println(startWith(prefix2));


    }
}