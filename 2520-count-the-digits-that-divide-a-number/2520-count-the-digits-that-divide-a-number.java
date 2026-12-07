class Solution {
    public int countDigits(int num) {
        int count = 0;
        int a = num;
        while(num>0){
            int digit = num % 10 ;
            num = num/10;
            if(a%digit == 0){
                count = count + 1;
            }
        }
        return count;
    }
}