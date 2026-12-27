class Solution {
    public boolean isValid(String s) {
        Map<Character,Character> par = Map.of(
            '}','{',
            ')','(',
            ']','['
        );
        Deque<Character> st = new ArrayDeque<>();

        for(int i=0; i<s.length(); i++){
            if(st.containsKey(s[i]) && par.get(s[i]) == st.peek()){
                st.pop();

            }
        
        else{
            return false;
        }
        st.push(s[i]);
        }
        return st.isEmpty();
    }
}
