import java.util.Arrays;

public class frog {

    public static int solve(int[] arr)
    {
        int id = arr.length;
        int[] dp = new int[arr.length];

        Arrays.fill(dp, Integer.MAX_VALUE);
        
        dp[0] = 0;

        int jump2 = Integer.MAX_VALUE;
        for(int i=1;i<id;i++)
        {
            int jump1 = dp[i-1] + Math.abs(arr[i]-arr[i-1]); 
            
            if(i>1){
             jump2 = dp[i-2] + Math.abs(arr[i]-arr[i-2]);
            }
            dp[i] = Math.min(jump1, jump2);
        }
     return dp[id-1];
    } 
    

    public static void main(String[] args) {
        int[] arr = {30,10,60,10,60,50};
        int res = solve(arr);
        System.out.println(res);
    }
    
}
