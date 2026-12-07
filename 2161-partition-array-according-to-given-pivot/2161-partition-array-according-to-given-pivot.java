class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int count =0;
        
        for(int i=0;i<nums.length;i++){
            if(nums[i] <= pivot){
                count++;
            }
        }

        int r=0,l=count;
        int found =0;
        int[] arr = new int[nums.length];
        

        for(int i=0;i<nums.length;i++){
            if(nums[i]<pivot){
                arr[r] = nums[i];
                r++;
            }
            if(nums[i]==pivot){
                found++;
            }
            if(nums[i]>pivot){
                arr[l] = nums[i];
                l++;
            }
        }

        while(found>0){
            arr[r] = pivot;
            r++;
            found--;
        }

        return arr;
        
    }
}