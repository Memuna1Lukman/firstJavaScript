public class Matrix {
    public static void main(String[] args) {
        double[][] matrix1 = {{2,3},{5,4}};
        double[][] matrix2 = {{6,5},{2,5}};
        int rows = matrix1.length;
        int cols = matrix2[0].length;
        double[][] sum = new double[rows][cols] ;
        double[][] minus = new double[rows][cols]; 
        double[][] transpose = new double[cols][rows];
        
        for ( int i = 0; i < rows; i++ ){
            for ( int j = 0; j < cols; j++ ){
                sum[i][j] = matrix1[i][j] + matrix2[i][j];
                minus[i][j] = matrix1[i][j] - matrix2[i][j];
                transpose[j][i] = matrix1[i][j];
            }
        }

        System.out.println("The matrix operations are: ");
        for ( int i = 0; i < rows; i++ ){
            for( int j = 0; j < cols; j++ ){
                System.out.print(sum[i][j] + " ");
                System.out.println(minus[i][j] + " ");
                System.out.println(transpose[]);
            }
            System.out.println();
        }
    }
}
