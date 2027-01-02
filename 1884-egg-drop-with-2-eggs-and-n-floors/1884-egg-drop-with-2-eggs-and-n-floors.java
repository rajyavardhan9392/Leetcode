class Solution {
    public int twoEggDrop(int n) {
        int moves=0,floor=0;
        while(floor<n){
            moves++;
            floor+=moves;
        }
        return moves;
    }
}