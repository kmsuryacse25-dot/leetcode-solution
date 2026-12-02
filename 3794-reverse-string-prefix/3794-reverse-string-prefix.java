class Solution {
    public String reversePrefix(String s, int k) {

        char temp = ' ';

        char[] arr = s.toCharArray();
        
        for(int i =0;i<k/2;i++){
            temp = arr[i];
           arr[i] = arr[k-i-1];
           arr[k-i-1] = temp;
        }
        
     return new String(arr);
    }
}