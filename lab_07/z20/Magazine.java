package z20;

public class Magazine extends LibraryItem {
    public static final int DEAFULT_LOAN_DAYS = 7;
    private final int issueNumber;

    public Magazine(int id, String title, int issueNumber) {
        super(id, title);
        if(issueNumber <= 0){
            throw new IllegalArgumentException("Numer wydania musi byc dodatni");
        }
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public int getLoanDays() {
        return DEAFULT_LOAN_DAYS;
    }
}
