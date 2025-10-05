import java.util.Random;

public class TypeA extends Thing {

    public TypeA() {
        super(45, 50, 'r');
    }

    @Override
    public void maybeTurn(Random rand) {
        int i = rand.nextInt(3); // 0,1,2
        if (i == 1) rightTurn();
        if (i == 2) leftTurn();
    }
}
