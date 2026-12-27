class Solution {
    public boolean isValid(String s) {
        Map<Character,Character> par = Map.of(
            '}','{',
            ')','(',
            ']','['
        );
        Deque<Character> st = new ArrayDeque<>();

        for(int i=0; i<s.length(); i++){
            Character c = s[i];
            if(st.containsKey(c) && par.get(c) == st.peek()){
                st.pop();

            }
        
        else{
            return false;
        }
        st.push(c);
        }
        return st.isEmpty();
    }
}
