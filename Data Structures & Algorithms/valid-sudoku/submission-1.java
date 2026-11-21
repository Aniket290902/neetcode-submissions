// class Solution {
//     public boolean isValidSudoku(char[][] board) {

//         for(int i=0;i<board.length;i++){
//             Set<Character>seen=new HashSet<>();
//             for(int j=0;j<board[i].length;j++){
//                 if(board[i][j]=='.')continue;
//                 if(seen.contains(board[i][j])==true)return false;
//                 seen.add(board[i][j]);
//             }
//         }

//         for(int i=0;i<9;i++){
//             Set<Character>seen=new HashSet<>();
//             for(int j=0;j<9;j++){
//                 if(board[j][i]=='.')continue;
//                 if(seen.contains(board[j][i])==true)return false;
//                 seen.add(board[j][i]);
//             }
//         }

//         for(int sq=0;sq<9;sq++){
//             Set<Character>seen=new HashSet<>();
//             for(int i=0;i<3;i++){
//                 for(int j=0;j<3;j++){
//                     int row=(sq/3)*3+i;
//                     int col=(sq%3)*3+j;

//                     if(board[row][col]=='.')continue;
//                     if(seen.contains(board[row][col])==true) return false;
//                     seen.add(board[row][col]);
//                 }
//             }
//         }
//         return true;

//     }
// }


class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> cols = new HashMap<>();
        Map<String, Set<Character>> squares = new HashMap<>();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                char val = board[r][c];
                if (val == '.') {
                    continue;
                }

                String boxKey = (r / 3) + "," + (c / 3);
                rows.putIfAbsent(r, new HashSet<>());
                cols.putIfAbsent(c, new HashSet<>());
                squares.putIfAbsent(boxKey, new HashSet<>());

                if (rows.get(r).contains(val)
                        || cols.get(c).contains(val)
                        || squares.get(boxKey).contains(val)) {
                    return false;
                }

                rows.get(r).add(val);
                cols.get(c).add(val);
                squares.get(boxKey).add(val);
            }
        }

        return true;
    }
}












