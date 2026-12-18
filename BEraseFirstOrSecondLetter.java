import java.util.*;
public class BEraseFirstOrSecondLetter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            String s = sc.next();
            int[] arr = new int[26];
            int cnt=0;
            long ans = 0;
            for(int i=0;i<n;i++){
                int temp = s.charAt(i)-'a';
                if(arr[temp]==0){
                    arr[temp] = 1;
                    cnt++;
                }
                ans+=cnt;
            }
            System.out.println(ans);
        }
    }
}
