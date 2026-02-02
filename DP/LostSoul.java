import java.util.*;
public class LostSoul{
    static Scanner sc = new Scanner(System.in);
    public static void solve(){
        int n = sc.nextInt();
        int a[]= new int[n];
        int b[]= new int[n];
        for(int i= 0; i< n; i++){
            a[i]= sc.nextInt();
        }
        for(int i= 0; i< n; i++){
            b[i]= sc.nextInt();
        }
        HashMap<Integer, Integer> hma = new HashMap<>();
        HashMap<Integer, Integer> hmb = new HashMap<>();
        int count= 0;
        for(int i= n-1; i>= 0; i--){
            if(a[i]==b[i]){
                count=i+1;
                break;
            }
            if(hma.containsKey(a[i])|| hmb.containsKey(b[i])){
                count=i+1;
                break;
            }else if(hma.containsKey(b[i])  && hma.get(b[i]) >i+1 || hmb.containsKey(a[i]) && hmb.get(a[i]) >i+1){
                count = i+1;
                break;
            }
            if(!hma.containsKey(a[i]) ) {
                hma.put(a[i], i);
            }
            if(!hmb.containsKey(b[i])){
                hmb.put(b[i], i);
            }
        }
        System.out.println(count);
    }
    public static void main(String args[]){
        int t = sc.nextInt();
        while(t-- > 0){
            solve();
        }
        sc.close();
        
    }
}