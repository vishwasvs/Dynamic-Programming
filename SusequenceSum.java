import java.util.Arrays;

public class SusequenceSum {

    public static int solve(int id,int[] arr)
    {
        int[] dp = new int[id+1];
        Arrays.fill(dp, -1);

        if(id == 0) return arr[0];
        if(id<0) return 0;

        if(dp[id] != -1) return dp[id]; 

        int pick = arr[id] + solve(id-2,arr);
        int notpick = 0 + solve(id-1,arr);


    return dp[id] =  Math.max(pick, notpick);
    }

    public static void main(String[] args) {
        int[] arr = {1,2,3,1};

        int res = solve(arr.length-1,arr);
        System.out.println(res);
    }
    
}
