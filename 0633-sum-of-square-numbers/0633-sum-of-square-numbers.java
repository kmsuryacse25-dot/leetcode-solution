class Solution {
    public boolean judgeSquareSum(int c) {

        int right = 0;
        int left =(int)Math.sqrt(c);
        long sum = 0;

        while(right<=left){
            sum = (long)right*right + (long)left*left;

            if(sum ==c){
                return true;
            }
            if(sum>c){
                left--;
            }
            if(sum<c){
                right--;
            }
        }
        return false;
    }
}