package z20;

public class Library {
    private final LibraryItem[] items;

    public Library(LibraryItem[] items) {
        this.items = items.clone();
    }

    public LibraryItem[] getItems() {
        return items.clone();
    }

    public void printLoanInformation(LibraryItem item){
        System.out.println("Informacje o wypozyczeniu: " + item.getInformation());
    }
}
