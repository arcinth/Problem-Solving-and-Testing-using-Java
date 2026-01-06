import java.util.*;

class Binary_Search{
    public static void main(String[] args){
        int[] arr={1,15,32,48,63,72};
        int target=32;
        int result=binarysearch(arr,target);
        System.out.println(result);
    }
    static int binarysearch(int[] arr, int target){
        int left=0;
        int right=arr.length-1;
        int mid =0;
        while (left<=right){
            mid=(left+right)/2;
            if (arr[mid]==target){
                return mid;
            }
            else if(target>arr[mid]){
                left=mid+1;
            }
            else{
                right=mid-1;
            }
        }
        return -1;  
    }
}