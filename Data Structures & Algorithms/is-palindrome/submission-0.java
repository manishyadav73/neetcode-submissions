class Solution {
    public boolean isPalindrome(String s) {
      String m=s.toLowerCase();
      int left=0;
      int right=m.length()-1;
      while(left<right){
        char f=m.charAt(left);
        char r=m.charAt(right);
        if(!Character.isLetterOrDigit(f))left++;
        else if(!Character.isLetterOrDigit(r))right--;
        else {

            if(f!=r)return false;
              left++;
        right--;
        }
      
      }
      return true;
    }
}
