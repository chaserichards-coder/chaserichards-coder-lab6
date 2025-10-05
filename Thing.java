import java.util.Random;

public abstract class Thing {
    protected int row;
    protected int col;
    protected int dir;      // 0=N, 1=E, 2=S, 3=W
    protected char lab;     // color

    public Thing(int row, int col, char lab) {
        this.row = row;
        this.col = col;
        this.lab = lab;
        this.dir = 0;
    }

    public void rightTurn() {
        dir = (dir + 1) % 4;
    }

    public void leftTurn() {
        dir = (dir + 3) % 4;
    }

    public void step() {
        // Movement: N, E, S, W
        final int[] dr = {-1, 0, 1, 0};
        final int[] dc = {0, 1, 0, -1};
        row += dr[dir];
        col += dc[dir];
    }

    public abstract void maybeTurn(Random rand);

    @Override
    public String toString() {
        return row + " " + col + " " + lab;
    }
}
