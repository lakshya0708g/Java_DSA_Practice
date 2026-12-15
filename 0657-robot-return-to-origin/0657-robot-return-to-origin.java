class Solution {
    public boolean judgeCircle(String moves) {
        int[] place = {0 ,0};

        for(char move : moves.toCharArray()){
            if (move == 'U'){
                place[0]++;
            }else if (move == 'D'){
                place[0]--;
            }else if (move == 'R'){
                place[1]++;
            }else if (move == 'L'){
                place[1]--;
            }
        }

        if(place[0] == 0 & place[1] == 0) {
            return true;
        }
        return false;
    }
}