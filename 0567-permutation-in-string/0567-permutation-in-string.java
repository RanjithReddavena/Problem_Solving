class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n=s1.length(),m=s2.length();
        if(n>m) return false;
        int[] freq=new int[26];
        for(char ch:s1.toCharArray()){
            freq[ch-'a']++;
        }
        int l=0;
        for(int r=0;r<m;r++){
            char c=s2.charAt(r);
            freq[c-'a']--;
            while(freq[c-'a']<0){
                freq[s2.charAt(l)-'a']++;
                l++;
            }
            if(r-l+1==n) return true;
        }
        return false;
    }
}