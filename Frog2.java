public class Frog2 {
    public static int solve(int id,int[] arr,int k)
    {
        int[] dp = {-1,-1,-1,-1,-1,-1};
        dp[0] = 0;
        if(dp[id] !=-1) return dp[id];

        int minsteps = Integer.MAX_VALUE;
        for(int j =0;j<=k;j++)
        {
            int jumps = solve(id-j,arr,k) + Math.abs(arr[id]-arr[id-j]);
            minsteps = Math.min(minsteps,jumps);
        }
        return dp[id] = minsteps;
    }
    public static void main(String[] args) {
        int[] arr = {30,10,60,10,60,50};
        int res = solve(6,arr,2);
        System.out.println(res);
    }
}

//by mermorization
//time complextity = 0(id)
//space complexity = 0(id) + 0(k)