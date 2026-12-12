class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int x:nums){
            set.add(x);
        }
        int max=0;
        for(int x:set){
            if(!set.contains(x-1)){
                int c=1,cn=x;
                while(set.contains(cn+1)){
                    cn++;c++;
                }
                max=Math.max(max,c);
            }
        }
        return max;
    }
}