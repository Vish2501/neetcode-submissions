class Solution {
    public boolean isValid(String s) {
        Map<Character,Character> par = Map.of(
            '}','{',
            ')','(',
            ']','['
        );
        Deque<Character> st = new ArrayDeque<>();

        for(int i=0; i<s.length(); i++){
            
            if(par.containsKey(s.charAt(i))){
                if( par.get(s.charAt(i)) == st.peek()){
                    st.pop();

                }
                else{
                    return false;

                }
                

            }
            else{
                st.push(s.charAt(i));

            }
        
        System.out.println(st);
        }
        return st.isEmpty();
    }
}
