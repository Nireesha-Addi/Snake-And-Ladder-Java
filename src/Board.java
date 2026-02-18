import java.util.*;


public class Board {
    private int size;
    private int totalIndex;
    private Map<Integer, BoardElement> boardElement = new HashMap<>();
    private Set<Integer> storageElement = new HashSet<>();

    public Board(int size) {
        this.size = size;
        this.totalIndex = size*size;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int getTotalIndex() {
        return totalIndex;
    }

    public void setTotalIndex(int totalIndex) {
        this.totalIndex = totalIndex;
    }

    public Map<Integer, BoardElement> getBoardElement() {
        return boardElement;
    }

    public void setBoardElement(Map<Integer, BoardElement> boardElement) {
        this.boardElement = boardElement;
    }

    public Set<Integer> getStorageElement() {
        return storageElement;
    }

    public void setStorageElement(Set<Integer> storageElement) {
        this.storageElement = storageElement;
    }

    public void addSnake() {

        Random random = new Random();

        for (int i = 0; i < size; ) {

            int head = random.nextInt(totalIndex - 1) + 1;
            if (head <= 1) continue;
            int tail = random.nextInt(head - 1) + 1;

            if (head == tail) continue;

            if (!storageElement.contains(head) && !storageElement.contains(tail)) {
                boardElement.put(head, new Snake(head, tail));
                storageElement.add(head);
                storageElement.add(tail);
                i++;
            }
        }
    }


    public void addLadder() {

        Random random = new Random();

        for (int i = 0; i < size; ) {

            int start = random.nextInt(totalIndex - 1) + 1;
            int end   = random.nextInt(totalIndex - start) + start + 1;

            if (start == end) continue;

            if (!storageElement.contains(start) && !storageElement.contains(end)) {
                boardElement.put(start, new Ladder(start, end));
                storageElement.add(start);
                storageElement.add(end);
                i++;
            }
        }
    }


}
