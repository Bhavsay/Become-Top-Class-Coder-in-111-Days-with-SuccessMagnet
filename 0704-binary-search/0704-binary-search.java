class Solution {
    public int search(int[] nums, int target) {
        
        int num = Arrays.binarySearch(nums, target);
        if(num<0){
            return -1;
        }
        return num;
    }
}