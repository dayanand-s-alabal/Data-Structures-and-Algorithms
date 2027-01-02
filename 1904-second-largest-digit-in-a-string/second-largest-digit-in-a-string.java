class Solution {
    public int secondHighest(String s) {
        int max1 = -1;
        int max2 = -1;
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int val = ch - '0';
                if(val > max1){
                    max2 = max1;
                    max1 = val;
                }else if(val > max2 && val < max1){
                    max2 = val;
                }
            }
        }
        return max2;
    }
}