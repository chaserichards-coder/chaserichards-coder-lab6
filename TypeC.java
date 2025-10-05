import java.util.Random;

public class TypeC extends Thing {
    private boolean toggle = true;

    public TypeC() {
        super(60, 50, 'y');
    }

    @Override
    public void maybeTurn(Random rand) {
        // Example diagonal movement
        if (toggle) rightTurn();
        else leftTurn();
        toggle = !toggle;
    }
}
