class HouseRobber{
    public static int rob(int[] nums) {
        if(nums.length == 1) return nums[0];
        int[] temp1 = new int[nums.length];
        int[] temp2 = new int[nums.length];
        for(int i=0;i<nums.length;i++)
        {
            if(i!=0) temp1[i] = nums[i];
            if(i!=nums.length-1) temp2[i] = nums[i];
        }
        return Math.max(rob1(temp1), rob1(temp2));
    }
    public  static int rob1(int[] nums) {
        int prev2 = 0;
        int prev1 = 0;

        for (int num : nums) {
            int curr = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public static void main(String[] args) {
        int[] nums = {2,3,2};
        int res = rob(nums);
        System.out.println(res);
    }
}