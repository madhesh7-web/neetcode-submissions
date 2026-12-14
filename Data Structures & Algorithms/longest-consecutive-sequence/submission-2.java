class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length==0)
        return 0;
        Arrays.sort(nums);
        int c=1;
        int max=1;
        int i=1;
        while(i<nums.length){
            if(nums[i]==nums[i-1]){
                i++;
                continue;
            }
            else if(nums[i]==nums[i-1]+1){
                c++;
                max=Math.max(max,c);
            }
            else{
                c=1;
            }
            i++;
        }
        return max;
    }
}
