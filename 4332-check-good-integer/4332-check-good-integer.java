class Solution {
    public boolean checkGoodInteger(int n) {
        int ss=0,ds=0;
        while(n>0){
            int dig=n%10;
            ds+=dig;
            ss+=dig*dig;
            n/=10;
        }
        return (ss-ds)>=50;
    }
}