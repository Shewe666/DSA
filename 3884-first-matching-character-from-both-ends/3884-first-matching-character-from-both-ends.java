class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for(int i =0;i<n;i++){
            if(s.charAt(i)==s.charAt(n-i-1)){
                return Math.min(i,n-i-1);
            }
        }
        return -1;
    }
}