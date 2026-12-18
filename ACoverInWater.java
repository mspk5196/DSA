import java.util.Scanner;

public class ACoverInWater{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-- > 0){
            int n = sc.nextInt();
            String s = sc.next();
            
            int cnt = 0;
            int ans = 0;
            for(int i=0;i<n;i++){
                if(cnt < 2 && s.charAt(i)=='.'){
                    cnt++;
                    ans+=cnt;
                }
                if(s.charAt(i) == '#'){
                    
                    cnt=0;
                }

                
            }
            System.out.println(ans);
        }
    }
}