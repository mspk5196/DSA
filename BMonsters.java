import java.util.*;

public class BMonsters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();

            int[][] nums = new int[n][2];
            for (int i = 0; i < n; i++) {
                int tp = sc.nextInt();
                if (tp % k == 0) {
                    nums[i][0] = k;
                    nums[i][1] = i;
                } else {
                    nums[i][0] = tp%k;
                    nums[i][1] = i;
                }
            }
            Arrays.sort(nums, (a,b)->{
                if(a[0]!=b[0]) return b[0]-a[0];
                return a[1]-b[1];
            });
            for (int i = 0; i<n; i++) {
                System.out.print(nums[i][1]+1+" ");
            }
            System.out.println("");
        }
    }
}