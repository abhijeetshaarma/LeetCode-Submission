class Solution {
    public boolean isPalindrome(int x) {
        int temp=x;
        int digit=0;
        int newnum=0;
        if(x<0){
            return false;
        }
        while(temp!=0){
            digit=temp%10;
            if(newnum>Integer.MAX_VALUE/10 || (newnum ==Integer.MAX_VALUE/10 && digit>7)){
                return false;
            }
            newnum=(newnum*10)+digit;
            temp=temp/10;
        }
        return x ==newnum;
        }
    }
