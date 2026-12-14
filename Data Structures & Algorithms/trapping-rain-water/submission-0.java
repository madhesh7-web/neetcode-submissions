class Solution {
    public int trap(int[] nums) {
        int l=0;
        int n=nums.length;
        int r=n-1;
        int left=nums[l];
        int right=nums[r];
        int t=0;
        
        while(l<r){
            if(left<right){
                l++;
                left=Math.max(left,nums[l]);
                t+=left-nums[l];
            }
            else{
                r--;
                right=Math.max(right,nums[r]);
                t+=right-nums[r];
            }
        }
        return t;
    }
}
