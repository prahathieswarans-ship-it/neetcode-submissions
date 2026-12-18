class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] result = new int[nums.length*2];
        int index = 0;
        for(int i = 0 ; i < nums.length;i++){
            result[index] = nums[i];
            index++;
        }

        for(int i = 0 ; i < nums.length;i++){
            result[index] = nums[i];
            index++;
        }
        return result;
    }
}