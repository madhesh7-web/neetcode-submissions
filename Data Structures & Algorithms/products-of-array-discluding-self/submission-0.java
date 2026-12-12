class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] out=new int[nums.length];
        int pre=1;
        int n=nums.length;
        for(int i=0;i<n;i++){
            out[i]=pre;
            pre*=nums[i];
        }
        int [] in=new int[n];
        int suf=1;
        for(int i=n-1;i>=0;i--){
            in[i]=suf;
            suf*=nums[i];
        }
        int[]res=new int[n];
        for(int i=0;i<n;i++){
            res[i]=in[i]*out[i];
        }
        return res;
    }
}  
