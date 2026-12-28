class Solution {
    public int sumOfPrimesInRange(int n) {
        String s = String.valueOf(n);
        String p = "";
        int sum = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            p += s.charAt(i);
        }
        int q = Integer.parseInt(p);
        
        // Swap if n > q so the loop always runs from smaller to larger
        if (n > q) {
            int temp = n;
            n = q;
            q = temp;
        }
        
        for (int i = n; i <= q; i++) {
            int count = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    count++;
                }
            }
            if (count == 2) {
                sum += i;
            }
        }
        return sum;
    }
}