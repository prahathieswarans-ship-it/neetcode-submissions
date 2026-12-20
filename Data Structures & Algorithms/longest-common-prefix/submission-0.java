class Solution {
    public String longestCommonPrefix(String[] strs) {
        int min = 201;
        for(int i = 0 ; i < strs.length; i++){
            if (strs[i].length() < min){
                min = strs[i].length();
            }
        }
        String prefix = "";
        for(int i = 0; i < min;i++){
            char c = strs[0].charAt(i);
            for(int j = 0; j < strs.length;j++){
                if (c != strs[j].charAt(i)){
                    return prefix;
                }
            }
            prefix += c;
        }
        return prefix;
    }
}