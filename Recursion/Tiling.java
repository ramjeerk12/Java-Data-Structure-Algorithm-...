public class Tiling {
    public static int tylingProblem(int n){
        if(n==0 || n == 1) return 1;

        int verticalTiles = tylingProblem(n-1);
        int horizontalTiles = tylingProblem(n-2);
        return verticalTiles + horizontalTiles;
    }

    public static void main(String args[]){
        int ans = tylingProblem(4);
        System.out.println(ans);

    }
}