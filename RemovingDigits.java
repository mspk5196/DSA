import java.util.Arrays;
import java.util.Scanner;

public class RemovingDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] dp = new int[n+1];

        Arrays.fill(dp, (int)1e9);
        dp[0] = 0;
        for(int i=1;i<=n;i++){
            String a = String.valueOf(i);
            for(char c : a.toCharArray()){
                int digit = c-'0';
                if(digit != 0){
                    dp[i] = Math.min(dp[i], dp[i-digit]+1);
                }
            }
        }
        System.out.println(dp[n]);
    }
    
}