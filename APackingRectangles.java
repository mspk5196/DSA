import java.util.*;
public class APackingRectangles {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        long w = scan.nextInt();
        long h = scan.nextInt();
        long n = scan.nextInt();

        long lo=0;
        long hi=1;
        while(!function(hi, w, h, n)){
            hi*=2;
        }

        while(lo<=hi){
            long mid = lo + (hi-lo)/2;

            if(function(mid, w, h, n)){
                hi = mid-1;
            }else{
                lo = mid+1;
            }
        }

        System.out.println(lo);
    }

    public static boolean function(long size, long w, long h, long n){
        long count = (size/w) * (size/h);
        return  count>=n;
    }
}