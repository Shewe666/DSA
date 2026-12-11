class Solution {
    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> res = new ArrayList<>();
       List<Integer> curr = new ArrayList<>();
       //index, nums , curr result;
       backtrack(0,nums, res, curr);
       return res;
    }
    public void backtrack(int index, int []nums, List<List<Integer>> res,List<Integer> curr){

        //base case
        if(index == nums.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        //add in the list
        curr.add(nums[index]);

        //pick 
        backtrack(index+1,nums,res,curr);

        //backtrack when base condition is met 
        curr.remove(curr.size()-1);

        backtrack(index+1, nums,res, curr);

    }
}