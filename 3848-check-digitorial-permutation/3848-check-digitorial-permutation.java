class Solution {

    public int factorial(int n) {
        int fact = 1;

        for (int i = 1; i <= n; i++) {
            fact *= i;
        }

        return fact;
    }

    public boolean isDigitorialPermutation(int n) {

        String s = String.valueOf(n);
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {

            int digit = s.charAt(i) - '0';

            sum += factorial(digit);
        }

        String str = String.valueOf(sum);

        char[] a = s.toCharArray();
        char[] b = str.toCharArray();

        java.util.Arrays.sort(a);
        java.util.Arrays.sort(b);

        return java.util.Arrays.equals(a, b);
    }
}