class Solution {
    private int slove(int head, int step, int remaing, boolean leftToRight) {
    if( remaing == 1) {
        return head;
    }

    if(leftToRight || remaing % 2 == 1){
        head += step;
    }
    remaing /= 2;

    step *= 2;

    leftToRight = !leftToRight;

    return slove(head, step, remaing, leftToRight);
    }
    public int lastRemaining(int n) {
        return slove(1,1,n,true);
    }
}