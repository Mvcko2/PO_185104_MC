public class Main {
    public static void main(String[] args) {

        System.out.println("--------zad1--------");
        Shape[] shapes1 = {
                new Circle(3.0),
                new Rectangle(4.0, 5.0),
                new Triangle(6.0, 2.5)
        };

        for (Shape shape : shapes1) {
            shape.printInformation();
        }

        System.out.println("--------zad2--------");
        Shape[] shapes2 = {
                new Circle(2.0),
                new Rectangle(3.0, 4.0),
                new Triangle(5.0, 3.0)
        };

        for (Shape shape : shapes2) {
            shape.printInformation();
        }

        System.out.println("--------zad3--------");
        Employee[] employees = {
                new Developer("Anna", 9000, 1500),
                new Manager("Jan", 11000, 3000),
                new Salesperson("Ewa", 7500, 0.1, 50000)
        };

        for (Employee employee : employees) {
            employee.printPayslip();
        }

        System.out.println("--------zad4--------");
        Printable[] elements = {
                new Invoice("FV-001", 1500.00),
                new Report("Raport kwartalny", "Sprzedaż wzrosła o 15%"),
                new Ticket("Koncert", "A12")
        };

        for (Printable element : elements) {
            element.print();
        }

        System.out.println("--------zad5--------");
        Report report = new Report("Test", "Treść testowa");

        Printable printable = report;
        Exportable exportable = report;
        Savable savable = report;

        printable.print();
        exportable.export();
        savable.save();

        System.out.println("Metody dostępne przez Printable: print(), printHeader()");
        System.out.println("Metody dostępne przez Exportable: export()");
        System.out.println("Metody dostępne przez Savable: save()");

        System.out.println("--------zad6--------");
        Printable invoice = new Invoice("FV-002", 200.0);
        Printable report2 = new Report("Test2", "Treść2");

        invoice.print();
        report2.print();

        System.out.println("--------zad7--------");
        C c = new C();
        c.hello();

        System.out.println("--------zad8--------");
        TextDocument doc = new TextDocument();
        doc.write("Przykładowa treść dokumentu");
        System.out.println("Odczyt: " + doc.read());

        System.out.println("--------zad9--------");
        Bird[] birds = {
                new Eagle(),
                new Sparrow(),
                new Penguin()
        };

        for (Bird bird : birds) {
            bird.eat();
            bird.breathe();
            if (bird instanceof Flyable flyable) {
                flyable.fly();
            } else {
                System.out.println("Ten ptak nie potrafi latać.");
            }
        }

        System.out.println("Nowy projekt jest lepszy, bo:");
        System.out.println("- Bird definiuje wspólne zachowanie (eat, breathe)");
        System.out.println("- Flyable to osobny interfejs tylko dla ptaków latających");

        System.out.println("--------zad10--------");
        System.out.println("Car – Engine: kompozycja (HAS-A) – samochód MA silnik");
        System.out.println("Dog – Animal: dziedziczenie (IS-A) – pies JEST zwierzęciem");
        System.out.println("House – Address: kompozycja/agregacja (HAS-A) – dom MA adres");
        System.out.println("Manager – Employee: dziedziczenie (IS-A) – manager JEST pracownikiem");
        System.out.println("Computer – Processor: kompozycja (HAS-A) – komputer MA procesor");
        System.out.println("Student – University: asocjacja (USES-A) – student KORZYSTA z uniwersytetu");
        System.out.println("Book – Author: agregacja (HAS-A) – książka MA autora");
        System.out.println("Order – PaymentMethod: kompozycja (HAS-A) – zamówienie MA metodę płatności");

        System.out.println("--------zad11--------");
        Car car = new Car();
        car.start();
        System.out.println("Dziedziczenie byłoby błędem, bo samochód NIE JEST silnikiem, a MA silnik (HAS-A).");

        System.out.println("--------zad12--------");
        OrderService service1 = new OrderService(new CardPayment());
        OrderService service2 = new OrderService(new BlikPayment());
        OrderService service3 = new OrderService(new TransferPayment());

        service1.checkout(100.0);
        service2.checkout(100.0);
        service3.checkout(100.0);

        System.out.println("--------zad13--------");
        ReportService badService = new ReportService();
        badService.generateReport();

        System.out.println("1. Nie, ReportService NIE JEST Database");
        System.out.println("2. Dziedziczenie użyte tylko po to, by odziedziczyć metodę save()");

        ReportService2 goodService1 = new ReportService2(new DatabaseStorage());
        ReportService2 goodService2 = new ReportService2(new FileStorage());
        ReportService2 goodService3 = new ReportService2(new ConsoleStorage());

        goodService1.generateReport();
        goodService2.generateReport();
        goodService3.generateReport();

        System.out.println("--------zad14--------");
        ReportService2 serviceDb = new ReportService2(new DatabaseStorage());
        ReportService2 serviceFile = new ReportService2(new FileStorage());
        ReportService2 serviceConsole = new ReportService2(new ConsoleStorage());

        serviceDb.generateReport();
        serviceFile.generateReport();
        serviceConsole.generateReport();


        System.out.println("--------zad15--------");
        System.out.println("Shape – klasa abstrakcyjna: wspólny stan (name), częściowa implementacja (printInformation), IS-A");
        System.out.println("Printable – interfejs: kontrakt/zdolność, może dotyczyć niezwiązanych klas (Invoice, Report, Ticket)");
        System.out.println("Employee – klasa abstrakcyjna: wspólny stan (name, baseSalary), częściowa implementacja, IS-A");
        System.out.println("Comparable – interfejs: kontrakt porównywania, implementowany przez wiele niezwiązanych klas");
        System.out.println("Vehicle – klasa abstrakcyjna: wspólny stan, IS-A");
        System.out.println("Encryptable – interfejs: zdolność szyfrowania, może dotyczyć różnych obiektów");
        System.out.println("NotificationSender – interfejs: zdolność wysyłania, wiele implementacji");
        System.out.println("Account – klasa abstrakcyjna: wspólny stan (balance, owner), IS-A, częściowa implementacja");
    }
}