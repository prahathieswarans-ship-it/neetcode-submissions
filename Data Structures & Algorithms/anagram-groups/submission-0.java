class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        HashMap<String,List<String>> map = new HashMap<>();
        for(int i = 0 ; i < strs.length ; i++){
            String str = strs[i];
            int[] frequency = new int[26];
            for(char c : str.toCharArray()){
                frequency[c - 'a']++;
            }
            String key = Arrays.toString(frequency);
            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(str);
        }
        return new ArrayList<>(map.values());
    }
}
