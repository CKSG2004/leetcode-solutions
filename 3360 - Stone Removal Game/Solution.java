class Solution {
    public boolean canAliceWin(int n) {
        Boolean f = false;
        int d = 10;
        if(n<10) return false;
        while(true){
            if(n-d<0){
                return (d % 2 == 0) ? false : true;
            }
            n=n-d;
            if(n<=0){
                return (d % 2 == 0) ? true : false;
            }
            d--;
        }     
    }
}