class Solution {
    public int maxProfit(int[] a) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        int n=a.length;
        for(int i=0;i<n;i++){
            if(a[i]<min){
                min=a[i];
            }
            if(a[i]-min>max){
                max=a[i]-min;
            }
        }
        return max;
    }
}
