public class Player {
    private int position;
    private int id;
    private boolean isReachedLastIndex;

    public Player(int id) {
        this.id = id;
        this.position = 0;
        this.isReachedLastIndex = false;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isReachedLastIndex() {
        return isReachedLastIndex;
    }

    public void setReachedLastIndex(boolean isReachedLastIndex) {
        this.isReachedLastIndex = isReachedLastIndex;
    }

    public int rollDice() {
        Dice dice = Dice.getInstance();
        return dice.rollDice();
    }
}
