class Solution {
    public void reverseString(char[] s) {
        int l = 0;
        char[] tmp = new char[s.length];
        int r = s.length-1;
        System.out.println(r);
        while(l<r){
            char temp1 = s[l];
            char temp2 = s[r];
            s[l] = temp2;
            s[r]= temp1;
            l++;
            r--;

        }
  
        
    }
}