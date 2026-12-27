class Solution {
    public boolean isValid(String s) {
        Map<Character,Character> match = Map.of(')', '(', '}', '{', ']', '[');
        System.out.println(match);
        Deque<Character> stack = new ArrayDeque<>();

        
        for(int i=0; i<s.length(); i++){
            if(match.containsKey(s.charAt(i))){
                if(stack.peekLast() == match.get(s.charAt(i))){
                    stack.pop();
                }
                else{
                    return false;
                }
            }
            else{
                stack.push(s.charAt(i));
            }
        }



        return true;
        
    }
}
