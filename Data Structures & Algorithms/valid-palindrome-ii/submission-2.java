class Solution {
    public boolean validPalindrome(String s) {
        int front = 0;
        int back = s.length() - 1;

        while (front < back){
            if (s.charAt(front) != s.charAt(back)){
                return isPalindrome(s,front + 1,back) || 
                isPalindrome(s,front,back - 1);
            }
            front++;
            back--;
        }    
        return true;
    }
    private boolean isPalindrome(String s,int front,int back){
        while (front < back){
            if (s.charAt(front) != s.charAt(back)){
                return false;
            }
            front++;
            back--;
        }
        return true;
    }
}