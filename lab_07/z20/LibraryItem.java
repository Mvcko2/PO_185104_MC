package z20;

public abstract class LibraryItem {
    private final int id;
    private final String title;
    private static int numberOfItmes = 0;

    public LibraryItem(int id, String title) {
        if(id <=0 ){
            throw new IllegalArgumentException("ID musi byc większe od 0");
        }
        if(title == null || title.isBlank()){
            throw new IllegalArgumentException("Tytył nie może być pusty.");
        }
        this.id = id;
        this.title = title;
        numberOfItmes++;
    }

    public int getId() {
        return this.id;
    }

    public String getTitle() {
        return this.title;
    }

    public static int getNumberOfItmes() {
        return numberOfItmes;
    }

    public abstract int getLoanDays();

    public String getInformation(){
        return this.title + " - " + getLoanDays() + "dni";
    }

    @Override
    public String toString(){
        return getClass().getSimpleName() + ": " + getInformation();
    }


}
