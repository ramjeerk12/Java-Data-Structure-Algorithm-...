public class PrefixProblem{
    static class Node {
        Node childrean[]= new Node[26];
        boolean eow =false;
        int freq;
        public Node(){
            for(int i= 0; i< 26; i++){
                childrean[i]= new Node();
            }
            freq=1;
        }
    }

    public static Node root = new Node();

    public static void insert(String str){
        Node curr= root;
        for(int i= 0; i< str.length(); i++){
            int idx = str.charAt(i)-'a';
            if(curr.childrean[idx]==null){
                curr.childrean[idx]= new Node();
            } else {
                curr.childrean[idx].freq++;
            }
            curr= curr.childrean[idx];
        }
        curr.eow= true;
    }

    public static void findPrefix(Node root, String ans){
        if(root==null) return;
        if(root.freq==1){
            System.out.println(ans) ;
            return;
        } 
        for(int i= 0; i< root.childrean.length; i++){
            if(root.childrean[i]!=null){
                findPrefix(root.childrean[i],ans+(char)(i+'a'));
            }
        }

    }

    public static void main(String args[]){
        String arr[] = {"zebra","dog","duck","dove"};
        for(int i= 0; i<arr.length; i++){
            String str = arr[i];
            insert(str);
        }
        root.freq= -1;
        findPrefix(root,"");
    }
}