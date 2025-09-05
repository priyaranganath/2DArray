public class StaircaseSearch {
    public static boolean staricaseSearch(int matrix[][],int key){


        // this is for the matrix which starts at last col and first row

//        int row=0,col= matrix[0].length-1;
//        while(row< matrix.length && col>=0){
//            if(matrix[row][col]==key){
//                System.out.println("Key found at (" + row + "," + col + ")");
//                return true;
//            }
//            else if(key>matrix[row][col]){
//                row++;
//            }
//            if(key<matrix[row][col]){
//                col--;
//            }
//        }
//        return false;

        int row= matrix.length-1;
        int col=0;
        while(row >= 0 && col< matrix.length){
            if(matrix[row][col]==key){
                System.out.println("Key found at ( " + row + "," + col + ")");
                return true;
            }
            if (key>matrix[row][col]){
                col++;
            }
            if(key<matrix[row][col]){
                row--;
            }
        }
        System.out.println("key not found");
        return false;
    }
    public static void main(String args[]){
        int matrix[][]={{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,39,50}};
        int key=32;
        staricaseSearch(matrix,key);
    }
}
