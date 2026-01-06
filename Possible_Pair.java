import java.util.*;

class Possible_Pair {
    public static void main(String[] args) {
        int[] arr={1,2,3};
        findpair(arr);
        
    }
    static void findpair(int[] arr){
        for (int i=0;i<arr.length;i++){
            for (int j =i+1;j<arr.length;j++){
                System.out.println(arr[i] + " " + arr[j]);


            }
        }
    }

    
}