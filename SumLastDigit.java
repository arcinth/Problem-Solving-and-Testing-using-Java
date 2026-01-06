class SumLastDigit {
    public static void main(String[] args) {

        int a = 123;
        int b = 456;

        int result = sumLastDigit(a, b);
        System.out.println(result);
    }

    static int sumLastDigit(int a, int b) {
        return (a % 10) + (b % 10);
    }
}
