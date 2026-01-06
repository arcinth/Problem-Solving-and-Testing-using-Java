import java.util.*;

class Kth_Smalest_element{
    public static void main(String[] args) {
        int[] arr={10, 4, 6, 8};
        int k= 3;
        int result=findk(arr,k);
        System.out.println(result);


    }
    static int findk(int[] arr,int k){
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<arr.length-i-1;j++){
                if (arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                
                }
            }



        }
        return arr[k-1];

    }
}