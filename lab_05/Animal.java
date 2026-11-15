public class Animal {

    private String name = "Bez nazwy";

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void makeSound() {
        System.out.println("Zwierzę wydaje dźwięk.");
    }

    public static void present(Animal animal) {
        System.out.println(animal);
        animal.makeSound();
    }

    public static void specialAction(Animal animal) {
        if (animal instanceof Dog dog) {
            dog.digHole();
        } else if (animal instanceof Cat cat) {
            cat.climb();
        }
    }

    public static void makeSoundV2(Animal animal) {
        animal.makeSound();
    }

}