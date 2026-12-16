class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        Arrays.sort(boxTypes,(a,b)->b[1]-a[1]);
        int n = boxTypes.length;
        int maxUnits=0;
        for (int b[]:boxTypes) {
           if(truckSize>=b[0]){
               maxUnits+=b[0]*b[1];
               truckSize-=b[0]; 
           }else{
             maxUnits+=truckSize*b[1];
             break;
           }
        }
        return maxUnits;
    }
}