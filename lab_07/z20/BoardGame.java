package z20;

public class BoardGame extends  LibraryItem implements Reservable{
    public static final int DEFAULT_LOAN_DAYS = 14;

    private final int minPlayers;
    private boolean reserved;

    public BoardGame(int id, String title, int minPlayers) {
        super(id, title);
        if(minPlayers <= 0){
            throw new IllegalArgumentException("Liczba graczy musi byc dodatnia");
        }
        this.minPlayers = minPlayers;
        this.reserved = false;
    }

    @Override
    public int getLoanDays() {
        return DEFAULT_LOAN_DAYS;
    }

    @Override
    public void reserve() {
        this.reserved = true;
    }

    @Override
    public boolean isReserved() {
        return this.reserved;
    }
}
