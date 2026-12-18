import java.util.Scanner;

public class ABinarySearch{
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        int n = sc.nextInt();

        int k = sc.nextInt();

        int[] arr = new int[n];
        int[] qr = new int[k];

        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        for(int i=0;i<k;i++){
            // qr[i] = sc.nextInt();
            if(isAvailable(arr, sc.nextInt())){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
        
    }

    public static boolean isAvailable(int[] arr, int target){
        int n = arr.length;
        int l = 0, h = n-1;
        while(l<=h){
            int mid = l + (h-l)/2;
            if(arr[mid] == target){
                return true;
            }
            else if(arr[mid] > target){
                h = mid-1;
            }
            else{
                l = mid+1;
            }
        }
        return false;
    }
}