import java.util.*;
public class DFlowers{
    static final int MOD = 1000000007;
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        int k = sc.nextInt();

        int[] dp = new int[100001];
        for(int i = 1; i<k; i++){
            dp[i] = 1;
        }
        dp[k] = 2;
        for(int i = k + 1; i<100001; i++){
            dp[i] = (dp[i-1] + dp[i - k]) % MOD;
        }

        //prefix sum
        int[] p = new int[100001];
        p[0] = dp[0];
        for(int i = 1; i<100001; i++){
            p[i] = (p[i-1] + dp[i]) % MOD;
        }

        while(t-- > 0){
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println((p[b] - p[a - 1]+MOD) % MOD);
        }
    }
}