class Solution {
    public String longestCommonPrefix(String[] strs) {
        int min = strs[0].length();
        for(int i = 0 ; i < strs.length; i++){
            if (strs[i].length() < min){
                min = strs[i].length();
            }
        }
        StringBuilder prefix = new StringBuilder();
        for(int i = 0; i < min;i++){
            char c = strs[0].charAt(i);
            for(int j = 1; j < strs.length;j++){
                if (c != strs[j].charAt(i)){
                    return prefix.toString();
                }
            }
            prefix.append(c);
        }
        return prefix.toString();
    }
}