public class ReportService2 {

    private Storage storage;

    public ReportService2(Storage storage) {
        this.storage = storage;
    }

    public void generateReport() {
        String report = "Raport";

        this.storage.save(report);
    }
}