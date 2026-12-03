class Solution {
    public boolean isPalindrome(int x) {
      boolean r = true;
      String s1 = String.valueOf(x);

      char[] arr = s1.toCharArray();

      for(int i =0;i<arr.length/2;i++){
        if(arr[i]!=arr[arr.length-i-1]){
            r = false;
            break;
        }
      }
      return r;  
    }
}