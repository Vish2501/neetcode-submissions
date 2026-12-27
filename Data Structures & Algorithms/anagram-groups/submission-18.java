class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        Map<char[], List<String>> ga = new HashMap<>();
        for(String s: strs){
            char[] key = s.toCharArray();

            ga.computeIfAbsent(key, k-> new ArrayList<>()).add(s);
        }
        List<List<String>> res = new ArrayList<>(ga.getValueSet());

        return res;

    }
}
