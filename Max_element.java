import java.util.*;

class Max_element{

public static void main(String[] args){
    int[] arr={1,2,3,4,5};
    int result = findmax(arr);
    System.out.println(result);
} 

static int findmax(int[] arr){
    int maxx=-1;
    for(int i=0;i<arr.length;i++){
        if (arr[i]>maxx){
            maxx=arr[i];
        }

    }
    return maxx;

}

}
