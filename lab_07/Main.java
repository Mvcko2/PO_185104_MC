import z11.A;
import z11.B;
import z14.*;
import z15.Developer;
import z15.Employee;
import z15.Manager;
import z2.*;
import z3.Company;
import z7.*;
import  z9.*;
import z8.*;
import  z10.*;
import z14.*;
import  z20.*;

import javax.crypto.spec.PSource;

public  class Main {

    static void main() {
        System.out.println("------------zad1-------------");
        System.out.println("------------zad2-------------");
        BankAccount k1 = new BankAccount("Grzegorz Bąk", 4500);
        BankAccount k2 = new BankAccount("Klementyna Bąk", 1200);

        BankAccount.Transaction t1 = k1.new Transaction("Wypłata", -500);
        BankAccount.Transaction t2 = k2.new Transaction("Wpłata", 500);

        t1.print();
        t2.print();

        System.out.println("------------zad3-------------");

        Company company = new Company("TechCorp");
        Company.Department department = company.new Department("IT");

        department.printNames();

        System.out.println("------------zad4-------------");
        System.out.println("Udostępnienie prostych metod zwracających standardowe typy (np. public boolean isValid(String password) oraz public String getErrorMessage(String password))");

        System.out.println("------------zad5-------------");
        String[] names = {"Anna", "Al", null, "   ", "Katarzyna"};
        validateNames(names);

        System.out.println("------------zad6-------------");
        int minimumLength = 5;
        //minimumLength = 10;
        class Validator {

            public boolean isValid(
                    String value
            ) {
                return value != null
                        && value.length()
                        >= minimumLength;
            }
        }
        System.out.println("Komunikat: local variables referenced from an inner class must be final or effectively final");
        System.out.println("Zmienna jest effectively final, jeśli nie została zadeklarowana ze słowem final, ale jej wartość po inicjalizacji nie jest już w żaden sposób modyfikowana.");

        System.out.println("------------zad7-------------");
        Validator emailValidator = new Validator() {

            @Override
            public boolean isValid(String value) {
                if (value == null) {
                    return false;
                }
                int atIndex = value.indexOf('@');
                return atIndex > 0 && value.indexOf('.', atIndex + 1) != -1;
            }
        };

        System.out.println(emailValidator.isValid("jan@domena.pl"));
        System.out.println(emailValidator.isValid("jandomena.pl"));
        System.out.println(emailValidator.isValid("jan@domena"));
        System.out.println(emailValidator.isValid(null));

        System.out.println("------------zad8-------------");
        Button button = new Button();
        button.setClickListener(new ClickListener() {
            @Override
            public void onClick() {
                System.out.println("Przycisk został kliknięty");
            }
        });

        button.click();


        System.out.println("------------zad9-------------");
        Task task = new Task() {

            private int counter = 0;
            @Override
            public void execute() {
            counter++;
                System.out.println(counter);
            }
        };


        task.execute();
        task.execute();
        task.execute();
        task.execute();

        System.out.println("------------zad10-------------");
        z10.Validator first = new NonBlankValidator();
        z10.Validator second = new NonBlankValidator();

        System.out.println(first.isValid("Java"));
        System.out.println(second.isValid("   "));
        System.out.println("------------zad11-------------");
        A object = new B();

        object.show();
        System.out.println("A(), B(), B.show");

        System.out.println("------------zad12-------------");

        System.out.println("------------zad13-------------");
        System.out.println("1. Pole balance ma modyfikator public, co pozwala na niekontrolowaną modyfikację salda spoza klasy");
        System.out.println("2. Pole owner jest static (wszystkie konta dzieliłyby jednego właściciela), a metoda deposit jest static (wpłata dotyczy konkretnego rachunku, nie całej klasy)");
        System.out.println("3. W konstruktorze instrukcje owner = owner i balance = balance przypisują się same do siebie zamiast zapisać wartości do pól obiektu przy użyciu this");
        System.out.println("4. Statyczna metoda deposit odwołuje się bezpośrednio do niestatycznego pola balance (non-static variable balance cannot be referenced from a static context)");

        System.out.println("------------zad14-------------");
        z14.Person student = new Student("Marek", 123456);
        student.identify();

        System.out.println("------------zad15-------------");
        Employee employee = new Developer("Marek", 1500);
        Employee employee1 = new Manager("Kuba", 1500, 300);

        System.out.println(calculate(employee));
        System.out.println(calculate(employee1));

        System.out.println("------------zad16-------------");
        System.out.println("Klasa abstrakcyjna: Notification (klasa bazowa dla EmailNotification, SmsNotification, PushNotification)");
        System.out.println("Interfejs: Loggable");

        System.out.println("------------zad17-------------");
        System.out.println("class Car extends Engine – błędna (samochód nie jest silnikiem, zachodzi relacja HAS-A). Należy zastosować kompozycję - klasa Car powinna posiadać pole private Engine engine");
        System.out.println("class Manager extends Employee – poprawna (menedżer jest pracownikiem – relacja IS-A)");
        System.out.println("class Order extends PaymentMethod – błędna (zamówienie nie jest metodą płatności – relacja HAS-A / USES-A). Należy zastosować kompozycję/asocjację - klasa Order powinna posiadać pole private PaymentMethod paymentMethod");
        System.out.println("class Dog extends Animal – poprawna (pies jest zwierzęciem – relacja IS-A)");
        System.out.println("class Computer extends Processor – błędna (komputer nie jest procesorem – relacja HAS-A). Należy zastosować kompozycję: klasa Computer powinna posiadać pole private Processor processor");

        System.out.println("------------zad18-------------");
        System.out.println("20");
        System.out.println("20");
        System.out.println("30");
        System.out.println("true");
        System.out.println("false");
        System.out.println("A -------");
        System.out.println("          | Box 20");
        System.out.println("B -------");
        System.out.println("C ------- Box 30");

        System.out.println("------------zad19-------------");
        System.out.println("show Animal");
        System.out.println("Dog");
        System.out.println("Wywołanie show(animal) rozstrzyga kompilator w czasie kompilacji na podstawie zadeklarowanego typu referencji animal, którym jest Animal, dlatego wybiera metodę show(Animal)");
        System.out.println("Wywołanie animal.sound() podlega dynamicznemu wiązaniu w czasie wykonania programu na podstawie rzeczywistego typu obiektu utworzonego w pamięci (Dog), dlatego wykonuje się Dog.sound()");

        System.out.println("------------zad20-------------");
        LibraryItem[] items = {new Book(1, "Wiedźmin", "Sapkowski"),
        new Magazine(2, "Magazyn", 5142), new BoardGame(3, "Monopoly", 2)};

        Library library = new Library(items);

        for(LibraryItem item : library.getItems()){
            System.out.println(item);
            library.printLoanInformation(item);
        }

        System.out.println(LibraryItem.getNumberOfItmes());

        Reservable rezerwacja = new Reservable() {
            private  boolean reserved = false;
            @Override
            public void reserve() {
                this.reserved = true;
            }

            @Override
            public boolean isReserved() {
                return this.reserved;
            }
        };

        System.out.println(rezerwacja.isReserved());
        rezerwacja.reserve();
        System.out.println(rezerwacja.isReserved());


    }


    public static void validateNames(String[] names){

        class NameValidator{
            public boolean isValid(String name){
                if(name == null){
                    return false;
                }
                else if(name.isBlank()){
                    return false;
                }
                else if (name.length() < 3) {
                    return false;
                }
                else
                return true;
            }

        }

        NameValidator validator = new NameValidator();

        for (String name : names){
            if(validator.isValid(name)){
                System.out.println("Poprawne: "+name);
            }
            else{
                System.out.println("Niepoprawne: " + name);
            }
        }
    }

    public static double calculate(
            Employee employee
    ) {
        return employee.calculateSalary();
    }
}