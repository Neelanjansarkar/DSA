class Solution {
    public int strStr(String haystack, String needle) {
        int n=needle.length();
        int len=haystack.length()-n;
        for(int i=0;i<=len;i++){
            if(needle.equals(haystack.substring(i,i+n))){
                return i;
            }
        }
        return -1;
    }
}