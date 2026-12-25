class Solution {
    public int missingNumber(int[] nums) {
        int n = nums.length;
        int total = 0;
        int sum = (n*(n+1))/2;
        for(int k :nums){
            total = total +k;
        }
        return sum - total;
    }
}