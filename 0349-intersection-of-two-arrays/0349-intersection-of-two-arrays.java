class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        
        int[] arr = new int[nums1.length];
        HashSet<Integer> set = new HashSet<>();
        int count =0;
        int k =0;

        for(int i =0;i<nums1.length;i++){
            count = 0;
            for(int j =0;j<nums2.length;j++){

                if(nums1[i] == nums2[j]){
                    count++;
                }

            }
            if(count > 0){
                if(set.contains(nums1[i])){
                    continue;
                }
                else{
                set.add(nums1[i]);
                arr[k] = nums1[i];
                k++;
               }
            }
        }
        return Arrays.copyOf(arr, k);
    }
}