package matrix;



public class matrix {
public static int[][] getResultant(int[][] A, int[][]B){
	
	int rowsA =A.length;
	int colsA =A[0].length;
	int rowsB =B.length;
	int colsB =B[0].length;
	
	//create result matrix
	int[][] result =new int[rowsA][colsB];
	
	//MULTIPLY A AND B
	for(int i=0; i <rowsA; i++) {
		for(int j = 0; j< colsB; j++) {
			for (int k=0; k<colsA; k++) {
				result[i][j] += A[i][k] * B[k][j];
			}
		}
	}
	return result;
   }
        public static void main(String[] args) {
        	
        	int[][] A =  {
        			{1, 2, 3},
        			{4, 5, 6}
        	};
        	
        	int[][] B = {
        			{7, 8},
        			{9, 10},
        			{11, 12}
        		
        	};
        	int [][] result =getResultant(A, B);
        	
        	
        	//print
        	System.out.println("Resultant Matrix:");
        	for(int i =0; i< result.length; i++) {
        		for(int j=0; j< result[0].length; j++) {
        			System.out.print(result[i][j] + " ");
        		}
        		System.out.println();
        	}
        }




}
