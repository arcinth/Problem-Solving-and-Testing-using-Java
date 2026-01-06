public class Sum_of_even {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        int result=findsum(arr);
        System.out.println(result);
    }
    static int findsum(int[] arr){
        int tot=0;
        for (int i=0;i<arr.length;i++){
            if (arr[i]%2==0){
                tot=tot+arr[i];
            }

        }
        return tot;
    }
    
}
