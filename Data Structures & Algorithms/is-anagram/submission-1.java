class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        char[] c=s.toCharArray();
        char[] a=t.toCharArray();
        Arrays.sort(c);
        Arrays.sort(a);

        // for(int i=0;i<s.length();i++){
        //     if(c[i]!=a[i]){
        //         return false;
        //     }
        // }
        String k=new String(c);
        String v=new String(a);
        if(!k.equals(v)){
            return false;
        }
        return true;
    }
}
