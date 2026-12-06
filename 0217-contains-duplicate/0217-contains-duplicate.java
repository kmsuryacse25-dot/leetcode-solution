class Solution {
    public boolean containsDuplicate(int[] nums) {

        HashMap<Integer,Integer> map = new HashMap<>();

        int max =0;
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            if(nums[i]>max){
                max = nums[i];
            }  
        }   

        for(int key : map.keySet()){
        if(map.get(key) > 1){
        return true;
         }
        }
        return false;     
    }
}