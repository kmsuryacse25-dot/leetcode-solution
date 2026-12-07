class Solution {
    public int countSeniors(String[] details) {

     int count =0;
    for(int i=0;i<details.length;i++){

         String s1 = details[i].substring(11,13);
         int m1 = Integer.parseInt(s1);

         if(m1>60){
            count++;

         }

    }

        return count;
    }
}