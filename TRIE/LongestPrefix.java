public class LongestPrefix{
    static class Node {
        Node childrean[]= new Node[26];
        boolean eow = false;
        Node(){
            for(int i= 0; i< 26; i++){
                childrean[i]= null;
            }
        }
    }

    public static Node root = new Node();

    public static void insert(String str){
        Node curr = root;
        for(int i= 0; i< str.length();i++ ){
            int idx = str.charAt(i)-'a';
            if(curr.childrean[idx]==null){
                curr.childrean[idx]= new Node();
            }
            curr = curr.childrean[idx];
        }
        curr.eow = true;

    } 

    public static String ans ="";

    public static void longestWord(Node root, StringBuilder temp){
        if(root==null){
            return;
        }
        for(int i= 0; i< 26; i++){
            if(root.childrean[i] != null && root.childrean[i].eow == true){
                char ch= (char)(i+'a');
                temp.append(ch);
                if(temp.length()>ans.length()){
                    ans = temp.toString();
                }
                longestWord(root.childrean[i],temp);
                temp.deleteCharAt(temp.length()-1);
            }
        }
    }

    public static void main(String args[]){
        String word[]= {"a", "banana","ap","app","appl","apple"};
        for(int i= 0; i< word.length; i++){
            String str = word[i];
            insert(str);
        }
        longestWord(root, new StringBuilder(""));
        System.out.println(ans);

    }
}