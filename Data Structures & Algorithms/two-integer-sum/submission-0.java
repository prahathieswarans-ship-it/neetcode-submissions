class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] arr = new int[] {0,1};
        for(int i = 0; i < nums.length;i++){
            for(int j = i ; j < nums.length;j++){
                if ( i != j && nums[i] + nums[j] == target){
                    arr = new int[] {i,j};
                    break;
                }
            }
        }
        return arr;
    }
}
