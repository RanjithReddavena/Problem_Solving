class Solution {
    public int myAtoi(String s) {
        s=s.trim();
        int sign=1,i=0;
        if(s.length()==0) return 0;
        if(s.charAt(i)=='+' || s.charAt(i)=='-'){
            if(s.charAt(i)=='-') sign=-1;
            i++;
        }
        long res=0;
        while(i<s.length() && Character.isDigit(s.charAt(i))){
            int digit=s.charAt(i)-'0';
            res=res*10+digit;
            if(res*sign>Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if(res*sign<Integer.MIN_VALUE) return Integer.MIN_VALUE;
            i++;
        }
        return (int)(res*sign);
    }
}