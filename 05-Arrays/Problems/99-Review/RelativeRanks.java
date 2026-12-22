// import java.util.*;

// class Solution {
//     public String[] findRelativeRanks(int[] score) {

//         int n = score.length;

//         Integer[] arr = new Integer[n];

//         for (int i = 0; i < n; i++) {
//             arr[i] = score[i];
//         }

//         Arrays.sort(arr, Collections.reverseOrder());

//         String[] ans = new String[n];

//         for (int i = 0; i < n; i++) {
//             for (int j = 0; j < n; j++) {

//                 if (score[i] == arr[j]) {

//                     if (j == 0)
//                         ans[i] = "Gold Medal";
//                     else if (j == 1)
//                         ans[i] = "Silver Medal";
//                     else if (j == 2)
//                         ans[i] = "Bronze Medal";
//                     else
//                         ans[i] = String.valueOf(j + 1);
//                 }
//             }
//         }

//         return ans;
//     }
// }