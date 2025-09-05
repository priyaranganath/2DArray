public class Practice {

    // sum of the numbers in the matrix

//    public static void sum(int matrix[][]){
//        int row=1;
//        int sum=0;
//               for(int col=0;col<=matrix[0].length-1;col++){
//                   sum+=matrix[row][col];
//
//               }
//        System.out.println("The sum of the elements in 2nd row is : " + sum);
//    }


    // count number of 7

//    public static void count(int matrix[][]){
//        int count=0;
//        for(int i=0;i< matrix.length;i++){
//            for(int j=0;j<=matrix[0].length-1;j++){
//                if(matrix[i][j]==7){
//                    count+=1;
//                }
//            }
//        }
//        System.out.println("The number of times 7 occured is : " + count);
//    }


    //transpose
    public static void transpose(int matrix[][]){
        int transpose[][]=new int[matrix[0].length][matrix.length];
       for(int row=0;row< matrix.length;row++){
           for(int col=0;col<matrix[0].length;col++){
               transpose[col][row]=matrix[row][col];
//               System.out.print(transpose[col][row] + " ");
               for(int i=0;i< transpose.length;i++){
                   for(int j=0;j<transpose[0].length;j++){
                       System.out.print(transpose[col][row] + " ");
                   }
               }
           }
           System.out.println();
       }
    }
    public static void main(String args[]){
//
//        int matrix[][]={{1,4,9},{11,4,3},{2,2,3}};
//        sum(matrix);

        int matrix[][]={{1,2,3},{4,5,6}};
        transpose(matrix);
    }
}




