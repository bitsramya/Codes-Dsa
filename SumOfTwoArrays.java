package Day2.Arrays;

public class SumOfTwoArrays {
    public static void main(String[] args) {
         int[] arr1=new int[]{1,2,3,4,5};
         int[] arr2=new int[]{6,7,8,9,10};

         int[] sum=new int[arr1.length];

         for(int i=0;i<arr1.length;i++){
            sum[i]=arr1[i]+arr2[i];
         }
         for(int j=0;j<arr1.length;j++){
            System.out.print(sum[j]+ " ");
         }
    }
}
