package Day2.Arrays;

public class EvenOddArray {
    public static void main(String[] args) {
        int[] arr=new int[]{1,2,3,4,5,6,7,8,9};
        int even=0,Odd=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even++;
            }
            else{
                Odd++;
            }

        }
        System.out.println("Even count: "+ even);
        System.out.println("Odd Count : " + Odd);

    }
}
