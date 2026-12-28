class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int ans = x;
        
        if (x < 70) {
            int timeTo70 = (70 - x) * fastRate;
            if (timeTo70 > t) {
                return x + t / fastRate;
            }
            ans = 70;
            t -= timeTo70;
        }
        
        ans += t / slowRate;
        return Math.min(ans, 100);
    }
}