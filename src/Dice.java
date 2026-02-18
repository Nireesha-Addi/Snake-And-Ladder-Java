import java.util.Random;
import java.util.Scanner;

public class Dice {

    private Dice() {

    }

    Random random = new Random();
    public int rollDice() {
        return random.nextInt(6) + 1;
    }

    static Dice obj = null;

    public static Dice getInstance() {
        if(obj == null) {
            obj = new Dice();
        }
        return obj;
    }
}
