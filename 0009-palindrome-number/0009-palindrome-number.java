class Solution {
    public boolean isPalindrome(int x) {
        int rev = 0 ;
        int n = x;
        while(x>0){
            int r = x % 10 ;
            rev = rev*10 + r ;
            x = x/10;
        }
        if(n == rev){
            return true;
        }
        return false;
    }
}