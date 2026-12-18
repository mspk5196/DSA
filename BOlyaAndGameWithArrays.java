import java.util.Scanner;
import java.util.*;
public class BOlyaAndGameWithArrays {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[] secondMinimums = new int[n];
            int smallestFirstMinimum = Integer.MAX_VALUE;
            for(int i=0;i<n;i++){
                int k = sc.nextInt();
                int[] arr = new int[k];
                for(int j=0;j<k;j++){
                    arr[j] = sc.nextInt();
                }
                Arrays.sort(arr);
                secondMinimums[i] = arr[1];
                smallestFirstMinimum = Math.min(smallestFirstMinimum, arr[0]);
            }
            int sumOfSecondMin=0;
            for(int a : secondMinimums){
                sumOfSecondMin+=a;
            }
            Arrays.sort(secondMinimums);
            int ans = sumOfSecondMin - secondMinimums[0] + smallestFirstMinimum;
            System.out.println(ans);
        }
    }
}
