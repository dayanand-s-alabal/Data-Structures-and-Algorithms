// class Solution {
//     public boolean containsABC(String s,int start, int end){
//         String t = "abc";
//         for(char ch : t.toCharArray()){
//             boolean found = false;
//             for(int i = start;i<=end;i++){
//                 if(s.charAt(i) == ch){
//                     found = true;
//                 }
//             }
//             if(!found){
//                 return false;
//             }
//         }
//         return true;
//     }
//     public int numberOfSubstrings(String s) {
//         int len = s.length();
//         int low = 0;
//         int high = 0;
//         int count = 0;
//         for(int i = 2;i<len;i++){
//             low = 0;
//             high = i;
//             while(high < len){
//                 if(containsABC(s,low,high)){
//                     count++;
//                 }
//                 low++;
//                 high++;
//             }
//         }
        
        
//         return count;
//     }
// }

// We use HashMap to solve this
class Solution{
    public int numberOfSubstrings(String s){
        // Map<Character,Integer> map = new HashMap<>();
        // map.put('a',-1);
        // map.put('b',-1);
        // map.put('c',-1);
        // int count = 0;
        // for(int i = 0;i<s.length();i++){
        //     char ch = s.charAt(i);
        //     map.put(ch,i);
        //     if(map.get('a') != -1 && map.get('b')!=-1 && map.get('c')!=-1){
        //         int lower = Math.min(Math.min(map.get('a'),map.get('b')),map.get('c'));
        //         count = count+lower+1;
        //     }
        // }
        int[] frequency = new int[3];
        int count = 0;
        for(int i = 0;i<3;i++){
            frequency[i] = -1;
        }
        for(int i = 0;i<s.length();i++){
            char ch = s.charAt(i);
            int index = ch - 'a';
            frequency[index] = i;
            if(frequency[0]!=-1&&frequency[1]!=-1&&frequency[2]!=-1){
                
                int lower = Arrays.stream(frequency).min().getAsInt();
                count = count + lower + 1;
            }
        }
        return count;
    }
}