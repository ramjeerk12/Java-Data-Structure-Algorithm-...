public class wordsBreak{
    static class Node {
        Node childrean[]= new Node[26];
        boolean eow=false;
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
            int idx = str.charAt(i)-'a';
            if(curr.childrean[idx]==null){
                curr.childrean[idx]=new Node();
            }
            curr = curr.childrean[idx];
        }
        curr.eow= true;
    }

    public static boolean search(String key){
        
        Node curr = root;
        for(int i= 0;i< key.length(); i++){
            int idx = key.charAt(i)-'a';
            if(curr.childrean[idx]==null) return false;
            curr=curr.childrean[idx];
        }
        return curr.eow==true;
    }

    public static boolean wordBreak(String str ){
        if(str.length()==0) return true;
        for(int i= 1;i<=str.length(); i++ ){
             if(search(str.substring(0,i)) && wordBreak(str.substring(i)))  return true;
        }
        return false;
       
    }

    public static void main(String args[]){
        String words[]= {"i","like","sam","samsung","mobile","nice"};
        for(int i= 0; i< words.length; i++){
            String str = words[i];
            insert(str);
        }
        String key = "il";
        System.out.println(wordBreak(key));




    }
}