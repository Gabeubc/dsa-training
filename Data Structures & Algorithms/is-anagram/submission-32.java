class Solution {
    public boolean isAnagram(String s, String t) {
        int[] count=new int[26];
        if(s.length()!=t.length()) return false;
        int l=s.length();
        for(int i=0, j=l-1; i<l; i++, j--){
            count[s.charAt(i)-'a']++;
            count[t.charAt(j)-'a']--;
        }
        boolean b=true;
        for(int i=0; b && i<l; i++){
            b=count[s.charAt(i)-'a']==0;
        }
        return b;
    }
}
