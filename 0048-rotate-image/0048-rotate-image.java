class Solution {
    public void rotate(int[][] matrix) {

        int temp =0;
        int n = matrix.length;

         for(int i =0;i<n;i++){
            for(int j =i+1;j<matrix[i].length;j++){
                temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        for(int i=0;i<n;i++){
            int l = n;
            for(int j =0;j<n/2;j++){

                   temp=matrix[i][j];
                   matrix[i][j] = matrix[i][l-1];
                   matrix[i][l-1] = temp;
                   l--;
            }
        }

       

       System.out.println(Arrays.deepToString(matrix));
        
    }
}