public class DiagonalSum {
    public static int diagonalSum(int matrix[][]){
        int sum=0;
//        for(int i=0;i< matrix.length;i++){
//            for(int j=0;j<matrix[0].length;j++){
//                if(i==j){
//                    sum+=matrix[i][j];                 // o(n^2) , not a optimised code
//                }
//                else if(i+j==matrix.length-1){
//                    sum+=matrix[i][j];
//                }
//            }
//        }

        for(int i=0;i< matrix.length;i++){
            sum+=matrix[i][i];                           // this is optimised code , o(n)
             sum+=matrix[i][matrix.length-i-1];
        }
        return sum;
    }
    public static void main(String args[]){
    int matrix[][]={{1,2,3,4},{5,6,7,8},{9,10,11,12},{13,14,15,16}};
        System.out.println(diagonalSum(matrix));
    }
}





// create primary and secondary diagonal
//primary diagonal (i==j)
//secondary diagonal (i+j=n-1)   (for optimised code , j=n-1-i)