class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int aditionalRocks) {
        int n = capacity.length;
       int [][] arr= new int[n][3];
       for(int i=0;i<n;i++){
        arr[i][0]=capacity[i];
        arr[i][1]=rocks[i];
        arr[i][2]=capacity[i]-rocks[i];
       }
       int count =0;
        Arrays.sort(arr,(a,b)->Integer.compare(a[2],b[2]));
        for(int a[]: arr){
            if(a[2]==0){
                count++;
            }
            else if(a[2]<=aditionalRocks){
                aditionalRocks-=a[2];
                count++;

            }else{
                break;
            }
            
        }
        return count;
    }
}