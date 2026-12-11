class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int []r=new int[k];
        int max=0;
        int l=0;
        int i=0;
        while(k>0){
            l=0;
            max=0;
            for(int x:map.keySet()){
                if(max<map.get(x)){
                    max=map.get(x);
                    l=x;
                }

            }
            r[i++]=l;
            map.put(l,0);
            k--;

        }
        return r;
    }
}
