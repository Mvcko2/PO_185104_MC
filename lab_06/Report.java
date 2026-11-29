public class Report implements Printable, Exportable, Savable {

    private String title;
    private String content;

    public Report(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public void print() {
        printHeader();
        System.out.printf("Raport: %s%n%s%n", this.title, this.content);
    }

    @Override
    public void export() {
        System.out.printf("Eksport raportu '%s' do PDF...%n", this.title);
    }

    @Override
    public void save() {
        System.out.printf("Zapis raportu '%s' do bazy danych...%n", this.title);
    }
}