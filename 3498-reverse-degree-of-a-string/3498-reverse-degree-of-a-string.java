class Solution {
    public int reverseDegree(String s) {
        int sum = 0;
        int prod = 1;

        for(int i =1;i<=s.length();i++){
            prod= i * ('z'-(int)s.charAt(i-1) +1);
            sum += prod;
        }
        return sum;
    }
}