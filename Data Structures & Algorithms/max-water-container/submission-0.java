class Solution {
    public int maxArea(int[] nums) {
        int max=0;
        int l=0;
        int n=nums.length;
        int r=n-1;
        int a=0;
        while(l<r){
            a=(r-l)*(Math.min(nums[l],nums[r]));
            max=Math.max(max,a);
            if(nums[l]<nums[r]){
                l++;
            }
            else{
                r--;
            }
        }
        return max;
    }
}
