class Solution {
    public boolean checkInclusion(String s1, String s2) {
        HashMap<Character,Integer> map=new HashMap<>();
        int n=s1.length();
        int m=s2.length();
        for(int i=0;i<n;i++){
            map.put(s1.charAt(i),map.getOrDefault(s1.charAt(i),0)+1);
        }
        int l=0;
        int r=0;
            HashMap<Character,Integer> map1=new HashMap<>();
        while(r<s2.length()){
            map1.put(s2.charAt(r),map1.getOrDefault(s2.charAt(r),0)+1);
            if(r-l+1==n){
                if(map.equals(map1)){
                    return true;
                }
                map1.put(s2.charAt(l),map1.get(s2.charAt(l))-1);
                if(map1.get(s2.charAt(l))==0){
                    map1.remove(s2.charAt(l));
                }
                l++;
            }
            r++;
        }
        return false;
    }
}
