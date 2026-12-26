class Solution {
    public String minWindow(String s, String t) {
        //here we use two pointers
        if(s.length() < t.length() || t.length() == 0){
            return "";
        }
        
        int len = s.length() -1;
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : t.toCharArray()){
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        int left = 0,right = 0;
        int required = t.length();
        int startIndex = 0;
        String ret = "";
        int minLen = Integer.MAX_VALUE;
        while(right <= len){
            char ch = s.charAt(right);
            if(map.containsKey(ch)){
                if(map.get(ch) > 0){
                    required--;
                }
                map.put(ch,map.get(ch)-1);
            }
            while(required == 0){
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    startIndex = left;
                }
                char leftchar = s.charAt(left);
                if(map.containsKey(leftchar)){
                    map.put(leftchar, map.get(leftchar) + 1);
                    if(map.get(leftchar) > 0){
                        required++;
                    }
                }
                left++;
            }
            right++;
        }
        return minLen == Integer.MAX_VALUE?"":s.substring(startIndex,startIndex+minLen);
    }
}