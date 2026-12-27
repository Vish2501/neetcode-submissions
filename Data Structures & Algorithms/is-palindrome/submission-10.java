class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder res = new StringBuilder();
        for(int i =0; i<s.length(); i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                res.append(Character.toLowerCase(s.charAt(i)));
                
            }

        }
        int l = 0;
        int r = res.length()-1;
        System.out.println(r);

        while(l<=r){
            if(res.charAt(r)!= res.charAt(l)){
                return false;
            }
            l +=1;
            r-=1;
        }
        System.out.println(res);
        return true;

        
    }
}
