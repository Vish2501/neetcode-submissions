class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        Map<String, List<String>> ga = new HashMap<>();
        for(String s: strs){
            int[] count = new int[26];
            for(char c: s.toCharArray()){
                count[c-'a'] +=1;
            }
            String key = Arrays.toString(count);
       

            ga.computeIfAbsent(key, k-> new ArrayList<>()).add(s);
        }
        List<List<String>> res = new ArrayList<>(ga.values());

        return res;

    }
}
