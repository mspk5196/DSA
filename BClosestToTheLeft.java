import java.util.*;

public class BClosestToTheLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        while (k-- > 0) {
            int q = sc.nextInt();
            int low = 0;
            int high = n - 1;
            int ans = -1;
            while (low <= high) {
                int mid = low + (high - low) / 2;
                if (arr[mid] > q) {
                    high = mid - 1;
                } else if (arr[mid] <= q) {
                    ans = mid;
                    low = mid + 1;
                } else {
                    high = mid - 1;
                }
            }

            System.out.println(ans+1);
        }
    }
}