public class Trie {
    // static class Node {
    //     Node childrean[]= new Node[26];
    //     boolean eow = false;
    //     Node(){
    //         for(int i= 0; i< 26; i++){
    //             childrean[i]= null;
    //         }
    //     }
    // }
    // public static Node root = new Node();

    static class Node {
        Node childrean[]= new Node[26];
        boolean eow = false;
        Node(){
            for(int i= 0; i< childrean.length; i++){
                childrean[i]=null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String str){
        Node curr = root;
        for(int i= 0; i<str.length(); i++ ){
            int idx= str.charAt(i)-'a';
            if(curr.childrean[idx]== null)
            curr.childrean[idx]= new Node();
            curr= curr.childrean[idx];
        }
        curr.eow= true;
    }

    public static boolean search(String str){
        Node curr = root;
        for(int i= 0; i< str.length(); i++){
            int idx = str.charAt(i)-'a';
            if(curr.childrean[idx]==null){
                return false;
            }
            curr= curr.childrean[idx];
        }
        return curr.eow==true;
    }
    public static void main(String args[]){
        String words[]= {"the","a","there","their","any","thee"};
        for(int i= 0; i< words.length; i++){
            String str= words[i];
            insert(str);
        }
        String key="their";
        System.out.println(search(key));


    }

}