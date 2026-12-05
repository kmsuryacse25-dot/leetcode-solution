class Solution {
    public int[] shuffle(int[] nums, int n) {

        int[] arr = new int[nums.length];
        int k =n;

        for(int i =0;i<nums.length;i=i+2){
            arr[i] = nums[i/2];
            arr[i+1] = nums[k];
            k++; 
        }

        return arr;
        
    }
}