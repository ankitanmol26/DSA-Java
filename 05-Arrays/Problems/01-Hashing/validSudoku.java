
// class Solution {
//     public boolean isValidSudoku(char[][] board) {

//         // 1. Check all rows
//         for (int i = 0; i < 9; i++) {
//             HashSet<Character> seen = new HashSet<>();

//             for (int j = 0; j < 9; j++) {
//                 char num = board[i][j];

//                 if (num == '.') {
//                     continue;
//                 }

//                 if (seen.contains(num)) {
//                     return false;
//                 }

//                 seen.add(num);
//             }
//         }

//         // 2. Check all columns
//         for (int j = 0; j < 9; j++) {
//             HashSet<Character> seen = new HashSet<>();

//             for (int i = 0; i < 9; i++) {
//                 char num = board[i][j];

//                 if (num == '.') {
//                     continue;
//                 }

//                 if (seen.contains(num)) {
//                     return false;
//                 }

//                 seen.add(num);
//             }
//         }

//         // 3. Check all 3x3 boxes
//         for (int row = 0; row < 9; row += 3) {
//             for (int col = 0; col < 9; col += 3) {

//                 HashSet<Character> seen = new HashSet<>();

//                 for (int i = row; i < row + 3; i++) {
//                     for (int j = col; j < col + 3; j++) {

//                         char num = board[i][j];

//                         if (num == '.') {
//                             continue;
//                         }

//                         if (seen.contains(num)) {
//                             return false;
//                         }

//                         seen.add(num);
//                     }
//                 }
//             }
//         }

//         return true;
//     }
// }
