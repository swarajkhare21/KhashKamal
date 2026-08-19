public class LinearDArray {
    public static boolean search2DArray(int[][] input, int target) {
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length; j++) {
                if (input[i][j] == target) {
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[] args) {
        
        int[][] input = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        int target = 5;
        boolean found = search2DArray(input, target);
        System.out.println("Target " + target + " found: " + found);
    }
}
