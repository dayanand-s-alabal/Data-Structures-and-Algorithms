class Solution {
    public int totalFruit(int[] fruits) {
        // The solution is using Two Pointers
        int max = Integer.MIN_VALUE;
        
            int low = 0;
            int high = 0;
            int first = -1;
            int second = -1;
            while(high < fruits.length){
                int val = fruits[high];
                if(val == first || val == second){

                }
                else if(first == -1){
                    first = val;
                }else if(second == -1){
                    second = val;
                }else {
                    // More than two distinct fruits
                    int prev = fruits[high - 1];

                    low = high - 1;

                    while (low > 0 && fruits[low - 1] == prev) {
                        low--;
                    }

                    first = prev;
                    second = val;
                }
                max = Math.max(max,high-low+1);
                high++;
            }
        return max;
    }
}

// class Solution {
//     public int totalFruit(int[] fruits) {

//         int low = 0;
//         int high = 0;
//         int max = 0;

//         int first = -1;
//         int second = -1;

//         while (high < fruits.length) {

//             int curr = fruits[high];

//             if (curr == first || curr == second) {
//                 // Fruit already belongs to one of the baskets
//             }
//             else if (first == -1) {
//                 first = curr;
//             }
//             else if (second == -1) {
//                 second = curr;
//             }
//             else {
//                 // More than two distinct fruits
//                 int prev = fruits[high - 1];

//                 low = high - 1;

//                 while (low > 0 && fruits[low - 1] == prev) {
//                     low--;
//                 }

//                 first = prev;
//                 second = curr;
//             }

//             max = Math.max(max, high - low + 1);

//             high++;
//         }

//         return max;
//     }
// }