class Solution {
    public String restoreString(String s, int[] indices) {
        char[] arr=new char[s.length()];
        int idx=0;
        for(int i=0;i<s.length();i++){
            arr[indices[idx]]=s.charAt(i);
            idx++;
        }
        return new String(arr);
    }
}