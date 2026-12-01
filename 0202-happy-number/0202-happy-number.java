class Solution {
    public boolean isHappy(int n) {
       
       HashSet<Integer> set = new HashSet<>();

        int temp = 0;
        int sum =0;
        while(temp !=1){

            while(n!=0){
                int d = n%10;
                sum+=(d*d);
                n = n/10;
            }
            temp = sum;
            n = sum;
            sum =0;

            if(set.contains(temp)){
                return false;
            }
            set.add(temp);
        }


        if(temp == 1){
            return true;
        }
        
        return false;
        
    }
}