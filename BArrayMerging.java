import java.util.*;
public class BArrayMerging {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int t = scan.nextInt();

        while (t-- > 0) {
            int n = scan.nextInt();

            int[] arr1 = new int[n];
            int[] arr2 = new int[n];

            for (int i = 0; i < n; i++) {
                arr1[i] = scan.nextInt();
            }

            for (int i = 0; i < n; i++) {
                arr2[i] = scan.nextInt();
            }

            int[] HM1 = new int[2*n+1];
            int[] HM2 = new int[2*n+1];

            int count=1;
            for(int i=1;i<n;i++){
                if(arr1[i]==arr1[i-1]){
                    count++;
                }else{
                    HM1[arr1[i-1]]=Math.max(HM1[arr1[i-1]],count);
                    count=1;
                }
            }
            HM1[arr1[n-1]]=Math.max(HM1[arr1[n-1]],count);

            count=1;
            for(int i=1;i<n;i++){
                if(arr2[i]==arr2[i-1]){
                    count++;
                }else{
                    HM2[arr2[i-1]]=Math.max(HM2[arr2[i-1]],count);
                    count=1;
                }
            }
            HM2[arr2[n-1]]=Math.max(HM2[arr2[n-1]],count);

            int ans=0;
            for(int i=0;i<=2*n;i++){
                ans=Math.max(ans,HM1[i]+HM2[i]);
            }
            System.out.println(ans);
        }

        scan.close();
    }
}