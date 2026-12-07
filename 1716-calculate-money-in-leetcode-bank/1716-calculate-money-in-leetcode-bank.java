class Solution {
    public int totalMoney(int n) {
        int sum = 0;
        int day = 0;
        int monday = 1;
        while (day < n) {
            sum += monday + (day % 7);
            day++;
            if (day % 7 == 0) {
                monday++;
            }
        }
        return sum;
    }
}