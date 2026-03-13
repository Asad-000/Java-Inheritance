class Animal {
    Animal() {
        System.out.println("Calling default constructor");
    }
    Animal(String type) {
        System.out.println("Type: " + type);
    }
}
class Dog extends Animal {
    Dog() {
        super("Animal");
        System.out.println("I am a Dog");
    }
}
class practice1 {
    public static void main (String[] args) {
        Dog d = new Dog();

    }
}