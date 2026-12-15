class Solution {
    public int characterReplacement(String s, int k) {
        int l=0;
        int r=0;
        int [] hash=new int[26];
        int maxf=0;
        int max=0;
        while(r<s.length()){
            char c=s.charAt(r);
            hash[c-'A']++;
            maxf=Math.max(maxf,hash[c-'A']);
            
            while(r-l+1-maxf>k){
                hash[s.charAt(l)-'A']--;
                l++;
                maxf=0;
                for(int i=0;i<26;i++){
                    maxf=Math.max(maxf, hash[i]);
                }
            }
            if(r-l+1-maxf<=k){
                max=Math.max(max,r-l+1);
            }
            r++;

        }
        return max;
    }
}
