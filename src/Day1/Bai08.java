package Day1;

import java.util.Arrays;

public class Bai08 {
    static int[][] chuyenVi(int[][] matrix) {
        int rows = matrix.length;        // số hàng: 2
        int cols = matrix[0].length;     // số cột: 3

        int[][] result = new int[cols][rows];   // đảo kích thước: 3 x 2

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[j][i] = matrix[i][j];    // đảo chỉ số
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
        System.out.println(Arrays.deepToString(chuyenVi(matrix)));
        // [[1, 4], [2, 5], [3, 6]]
    }
}
