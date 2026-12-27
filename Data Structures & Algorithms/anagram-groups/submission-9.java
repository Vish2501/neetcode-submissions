class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

       
        Map<String, List<String>> res = new HashMap<>();
        for(String sub: strs){
             int[] freq = new int[26];
            for(int i =0; i<sub.length();i++){
                char c = sub.charAt(i);
                freq[c - 'a']++;  
            }
            String key = Arrays.toString(freq);
            res.putIfAbsent(key, new ArrayList<>());
            res.get(key).add(sub);

        }

        System.out.println(res);


      

        return new ArrayList<>(res.values());
        
    }
}
