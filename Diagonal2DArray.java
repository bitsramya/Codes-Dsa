package Day3.Assignment;

public class Diagonal2DArray {
    public static void main(String[] args) {
        int[][] arr={{1,2,3},{1,2,3},{1,2,3}};
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if (i==j) {
                    System.out.print(arr[i][j]+" ");
                }
            }
        }
        for(int i=0;i<arr.length;i++){
            for (int j=0;j<arr.length;j++){
                if (i+j==arr.length-1) {
                    System.out.print(arr[i][j]+" ");
                }
            }
        }

    }
}
