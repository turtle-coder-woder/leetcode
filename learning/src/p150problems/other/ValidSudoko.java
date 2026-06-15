package p150problems.other;

import java.util.*;

public class ValidSudoko {
    public boolean isValidSudoku(char[][] board) {
        Set<Character> set = new HashSet<>();
        //check all rows first
        for(int i=0;i<9;i++){
            set = new HashSet<>();
            for(int j=0;j<9;j++){
                Character curr = board[i][j];
                if(!curr.equals('.')){
                    if(set.contains(curr)){
                        return false;
                    }
                    set.add(curr);
                }
            }
        }

        //check all cols now
        for(int j=0;j<9;j++){
            set = new HashSet<>();
            for(int i=0;i<9;i++){
                Character curr = board[i][j];
                if(!curr.equals('.')){
                    if(set.contains(curr)){
                        return false;
                    }
                    set.add(curr);
                }
            }
        }

        //check all 3*3 boxes
        for(int ii=0;ii<9;ii=ii+3){
            for(int jj=0;jj<9;jj=jj+3){

                set = new HashSet<>();
                for(int i=ii;i<ii+3;i++){
                    for(int j=jj;j<jj+3;j++){
                        Character curr = board[i][j];
                        if(!curr.equals('.')){
                            if(set.contains(curr)){
                                return false;
                            }
                            set.add(curr);
                        }
                    }
                }

            }
        }
        return true;
    }
}
