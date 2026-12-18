import java.util.Arrays;
import java.util.Scanner;

public class MinimizingCoins{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        int[] arr = new int[n];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int[] dp = new int[k+1];

        Arrays.fill(dp, (int)1e9);
        dp[0] = 0;

        for(int i=1;i<=k;i++){
            for(int j=0;j<n;j++){
                if(arr[j] <=i){
                    dp[i] = Math.min(dp[i], dp[i-arr[j]]+1);
                }
            }
        }
        if(dp[k] == (int)1e9){
            System.out.println(-1);
            return;
        }
        System.out.println(dp[k]);
    }
}