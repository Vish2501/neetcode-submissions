class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        // int [] key = new int [27];
        // System.out.println(Arrays.toString(key));
        Map<String, List<String>> group = new HashMap<>();
        for(int i = 0; i < strs.length; i++){
            int [] char_arr = new int [26];
            for(char c: strs[i].toCharArray()){
                System.out.println((int) c);
             
                char_arr[c - 'a'] +=1;
            }
            // System.out.println();
            group.computeIfAbsent(Arrays.toString(char_arr), key -> new ArrayList<>());
            group.get(Arrays.toString(char_arr)).append(strs[i]);
        }
        List<List<String>> st = new ArrayList<>(group.values());

        return st;
    }
}
