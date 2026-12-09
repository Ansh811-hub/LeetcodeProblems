class Solution {
    public int distMoney(int money, int children) {

        if (money < children) return -1;

        money -= children;

        int a = money / 7;
        int remained = children - a;
        int remainedmoney = money - a * 7;

        if (a > children) {
            return children - 1;
        }

        if (remained == 0 && remainedmoney > 0) {
            return a - 1;
        }

        if (remained == 1 && remainedmoney == 3) {
            return a - 1;
        }

        return a;
    }
}
