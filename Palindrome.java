public class Palindrome {
    public static void main(String[] args) {
        int n=121;
        int result=palindrome(n);
        System.out.println(result);

    }
    static int palindrome(int n){
        int temp=n;
        int digit=0;
        int rev=0;
        while(temp>0){
            digit=temp%10;
            rev=rev*10+digit;
            temp=temp/10;
        }
        if (rev==n){
            return 1;
        }
        else{
            return 0;
        }
        
    }
}
