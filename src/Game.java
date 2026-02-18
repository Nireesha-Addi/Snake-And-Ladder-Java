import java.util.ArrayList;
import java.util.List;

public class Game {
    private Board board;
    private List<Player> players = new ArrayList<>();
    private int size;
    private int noOfPlayers;

    public Game(int size, int noOfPlayers) {
        this.size = size;
        this.noOfPlayers = noOfPlayers;
        board = new Board(size);
    }

    public void intialize() {
        initializePlayers();
        board.addLadder();
        board.addSnake();
    }

    public void initializePlayers() {
        for(int i=0; i<noOfPlayers; i++) {
            players.add(new Player(i+1));
        }
    }

    public void play() {

        System.out.println("play start");
        System.out.println("Players count: " + players.size());

        while (players.size() > 1) {

            for (int i = 0; i < players.size(); i++) {

                Player currentPlayer = players.get(i);

                int value = currentPlayer.rollDice();
                int currentPosition = currentPlayer.getPosition();

                if (value + currentPosition <= size * size) {
                    move(currentPlayer, value + currentPosition);
                }

                // 🏆 Player finished → remove from game
                if (currentPlayer.isReachedLastIndex()) {
                    System.out.println("🏆 Player " + currentPlayer.getId() + " WON and exited the game");
                    players.remove(i);
                    i--; // 🔴 IMPORTANT: adjust index after removal
                }
            }
        }

        System.out.println("🎯 Player " + players.get(0).getId() + " is the last remaining player");
    }


    private void move(Player player, int position) {

        // CASE 1: Snake or Ladder present
        if (board.getBoardElement().containsKey(position)) {

            BoardElement boardElement = board.getBoardElement().get(position);

            if (BoardElementType.SNAKE.equals(boardElement.getType())) {
                System.out.println("Position at the Snake head");
                int tail = boardElement.getEnd();
                player.setPosition(tail);
                System.out.println("Player " + player.getId() + " Moved to the Position: " + tail);
            }
            else if (BoardElementType.LADDER.equals(boardElement.getType())) {
                System.out.println("Position at the Ladder");
                int end = boardElement.getEnd();
                player.setPosition(end);
                System.out.println("Player " + player.getId() + " Moved to the positon: " + end);
            }
        }
        // CASE 2: Normal move (THIS WAS MISSING)
        else {
            player.setPosition(position);
            System.out.println("Player " + player.getId() + " Moved to the Position: " + position);
        }

        // WIN CHECK (must be outside)
        if (player.getPosition() == size * size) {
            System.out.println("Player " + player.getId() + " reached last index");
            player.setReachedLastIndex(true);
        }
    }


    private boolean onePlayerleft() {
        int reachedLastIndex = 0;

        for(int i=0; i<players.size(); i++) {
            if(players .get(i).isReachedLastIndex()) {
                reachedLastIndex++;
            }
        }

        return players.size() - reachedLastIndex ==1;
    }

}
