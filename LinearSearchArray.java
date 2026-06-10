package Day2.Arrays;

public class LinearSearchArray {
    public static void main(String[] args) {
        int[] arr=new int[]{1,2,3,4,5};
        int target=5;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("Element found at index "+ i);
                return;
            }
        }
        System.out.println("Element not found...!!");
    }
}
