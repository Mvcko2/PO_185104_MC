public class Main {
    public static void main() {

        System.out.println("--------zad1--------");
        Animal first = new Dog();
        Animal second = new Cat();

        first.makeSound();
        second.makeSound();
        //1. Typ referencji first to Animal
        //2. Rzeczywisty typ obiektu to Dog
        //3. Zostanie wykonana wersja metody makeSound() z klasy Dog
        //4 Nie, ponieważ w referencji Animal nie ma takiej metody

        System.out.println("--------zad2--------");
        Animal[] animals = {
                new Animal(),
                new Dog(),
                new Cat(),
                new Cow(),
                new Sheep()
        };

        for (Animal animal : animals) {
            animal.makeSound();
        }

        System.out.println("--------zad3--------");
        Animal.present(new Dog());
        Animal.present(new Cat());
        Animal.present(new Cow());
        //Nie potrzebujemy trzech osobnych metod, bo Dog, Cat i Cow dziedziczą po Animal.
        // Metoda przyjmująca Animal przyjmie każdy z tych obiektów,
        // a w trakcie działania programu sama wywoła się odpowiednia wersja makeSound()

        System.out.println("--------zad4--------");
        Employee[] employees = {
                new Developer("Anna", 9000, 1500),
                new Tester("Piotr", 60, 160),
                new Manager("Jan", 11000, 3000),
                new Administrator("Ewa", 7500)
        };

        for (Employee employee : employees) {
            System.out.printf("%s: %.2f zł%n", employee.getName(), employee.calculateSalary());
        }

        System.out.println("--------zad5--------");
        Dog dog = new Dog();
        Animal animal = dog;

        dog.makeSound();
        dog.digHole();
        dog.setName("Reksio");

        animal.makeSound();
        // animal.digHole();

        System.out.println("Odczyt przez animal: " + animal.getName());

        animal.setName("Burek");
        System.out.println("Odczyt przez dog: " + dog.getName());
        //1. Przez dog można wywołać metody zdefiniowane w Dog, nadpisane makeSound() oraz odziedziczone z Animal
        //2. Przez animal można wywołać wyłącznie metody zadeklarowane w Animal
        //Upcasting nie tworzy nowego obiektu, to ten sam obiekt w pamięci, zmienia się tylko typ referencji

        System.out.println("--------zad6--------");
        Animal first2 = new Dog();
        Animal second2 = new Cat();

        if (first2 instanceof Dog) {
            Dog dog2 = (Dog) first2;
            dog2.digHole();
        }

        if (second2 instanceof Cat) {
            Cat cat2 = (Cat) second;
            cat2.climb();
        }

        //Dog dog2 = (Dog) second;  java.lang.ClassCastException

        System.out.println("--------zad7--------");
        Animal first3 = new Dog();
        Animal second3 = new Cat();

        Animal.specialAction(first3);
        Animal.specialAction(second3);

        System.out.println("--------zad8--------");
        Animal.makeSoundV2(first3);
        //Jest bardziej rozszerzalna, ponieważ gdy dopiszemy nową klasę (np. Sheep),
        // to nie trzeba w ogóle ruszać tej metody ani dopisywać kolejnych if-ów z instanceof.
        // Polimorfizm sam dobierze właściwą wersję makeSound()

        System.out.println("--------zad9--------");
        Parent object = new Child();

        //Parent
        //Child
        System.out.println(object.value);
        System.out.println(object.getValue());
        //Pola nie są polimorficzne, więc wartość bierze się z typu referencji (Parent),
        // a nadpisane metody działają dynamicznie, więc wywołuje się wersja z faktycznego typu obiektu (Child)

        System.out.println("--------zad10--------");
        //1 Kompilator wybierze identify(Animal)
        //JVM wykona makeSound() z Dog
        //Przeciążanie metod rozstrzyga się już przy kompilacji na podstawie typu referencji (Animal),
        // a nadpisywanie dopiero podczas działania programu na podstawie prawdziwego typu obiektu (Dog)

        identify(animal);
        animal.makeSound();

        System.out.println("--------zad11--------");
        Animal animal2 = new GuideDog();

        //true
        //true
        //true
        //fale
        //false
        //true

        System.out.println(animal2 instanceof Animal);
        System.out.println(animal2 instanceof Dog);
        System.out.println(animal2 instanceof GuideDog);
        System.out.println(animal2.getClass() == Animal.class);
        System.out.println(animal2.getClass() == Dog.class);
        System.out.println(animal2.getClass() == GuideDog.class);

        System.out.println("--------zad12--------");
        Payment[] payments = {
                new CardPayment(),
                new BlikPayment(),
                new TransferPayment()
        };

        for (Payment payment : payments) {
            payment.pay(99.99);
        }
        System.out.println("--------zad13--------");
        Shape[] shapes = {
                new Circle(3.0),
                new Rectangle(4.0, 5.0),
                new Triangle(6.0, 2.5)
        };

        for (Shape shape : shapes) {
            printShape(shape);
        }
    }

    static void identify(Animal animal) {
        System.out.println("Animal");
    }

    static void identify(Dog dog) {
        System.out.println("Dog");
    }

    public static void printShape(Shape shape) {
        System.out.printf("%s – pole: %.2f%n", shape.getName(), shape.area());
    }
}