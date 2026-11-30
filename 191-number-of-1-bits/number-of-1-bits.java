// class Solution {
//     public String convert2Binary(int n){
//         String res = "";
//         while(n != 1){
//             if(n%2 == 1) res+='1';
//             else res+='0';
//             n = n/2;
//         }
//         if(n%2 == 1){
//             res+='1';
//         }
//         String reversed = new StringBuilder(res).reverse().toString();

//         return reversed;
//     }
//     public int hammingWeight(int n) {
//         String binary = convert2Binary(n);
//         int count = 0;
//         for(char ch : binary.toCharArray()){
//             if(ch == '1'){
//                 count++;
//             }
//         }
//         return count;
//     }
// }

class Solution {
    public int hammingWeight(int n) {
        int count = 0;

        while (n != 0) {
            count += (n & 1);
            n = n >>> 1;
        }

        return count;
    }
}