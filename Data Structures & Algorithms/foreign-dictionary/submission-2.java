class Solution {
    private Map<Character, Set<Character>> adj;
    private Map<Character, Boolean> visited;
    private List<Character> result;

    public String foreignDictionary(String[] words) {
        adj = new HashMap<>();
        for (String w : words) {
            for (char ch : w.toCharArray()) {
                adj.putIfAbsent(ch, new HashSet<>());
            }
        }

        for (int i = 0; i < words.length - 1; i++) {
            String w1 = words[i];
            String w2 = words[i + 1];
            int x = 0;
            while (x < w1.length() && x < w2.length() && w1.charAt(x) == w2.charAt(x)) {
                x++;
            }
            if (x == w1.length() || x == w2.length()) {
                if (w1.length() > w2.length())
                    return "";
                continue;
            }
            adj.get(w1.charAt(x)).add(w2.charAt(x));
        }
        System.out.println(adj);

        visited = new HashMap<>();
        result = new ArrayList<>();
        for(char c: adj.keySet()){
            if(dfs(c)){
                return "";
            }
        }
        Collections.reverse(result);
        StringBuilder sb = new StringBuilder();
        for (char c : result) {
            sb.append(c);
        }
        return sb.toString();

    }

    private  boolean dfs (char ch){
        if(visited.containsKey(ch)){
            return visited.get(ch);
        }
        visited.put(ch,true);
        for(char next:adj.get(ch)){
            if(dfs(next)){
                return true;
            }
        }

        visited.put(ch,false);
        result.add(ch);
        return false;
    }
}
