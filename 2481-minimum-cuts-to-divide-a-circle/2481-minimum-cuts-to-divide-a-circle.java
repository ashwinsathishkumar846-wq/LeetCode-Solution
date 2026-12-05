class Solution {
    public int numberOfCuts(int n) {
        if (n % 2 == 0){
           return n = n/2;
        }
        else if(n>1 && n % 2 != 0){
            return n;
        }
        else{
            return 0;
        }
            
        }
        }
