class Solution {
    public int firstMissingPositive(int[] nums) {
        
    HashMap<Integer, Integer> map = new HashMap<>();
    int r = 0;

   for(int i = 0; i < nums.length; i++) {

    if(map.containsKey(nums[i])) {
        map.put(nums[i], map.get(nums[i]) + 1);
    }
    else {
        map.put(nums[i], 1);
    }
}

  for(int i = 1;i<=nums.length+1;i++){

     if(map.containsKey(i)==false){
        r = i;
        break;
        
     }
  }

    return r;

    }
}