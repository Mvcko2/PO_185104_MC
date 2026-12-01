package z20;

public class Book extends LibraryItem implements Reservable {
    public static int DEFAULT_LOAN_DAYS = 30;
    private final String author;
    private boolean reserved;

    public Book(int id, String title, String author) {
        super(id, title);
        if(author == null || author.isBlank()){
            throw new IllegalArgumentException("Autor nie moze byc pusty");
        }
        this.author = author;
        this.reserved = false;
    }

    @Override
    public int getLoanDays() {
        return DEFAULT_LOAN_DAYS;
    }

    @Override
    public void reserve(){
        this.reserved = true;
    }

    @Override
    public boolean isReserved(){
        return this.reserved;
    }
}
