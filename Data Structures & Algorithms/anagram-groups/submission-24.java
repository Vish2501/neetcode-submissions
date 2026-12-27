class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> ga = new HashMap<>();
        for(String s: strs){
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(c_array);

            ga.computeIfAbsent(key, k-> new ArrayList<>()).add(s);
        }
        List<List<String>> res = new ArrayList<>(ga.values());

        return res;

    }
}
