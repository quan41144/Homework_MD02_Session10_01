package hwss1001;

public class Dog extends Animal{
    public String name;

    public Dog(String name) {
        this.name = name;
    }
    public void makeSound() {
        super.makeSound();
    }
    public void dogName() {
        System.out.println("Dog name: " + name);
    }
}
