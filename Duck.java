class Duck implements Bird {
    @Override
    public void fly() {
        System.out.println("The duck is flying.");
    }

    @Override
    public void makeSound() {
        System.out.println("The duck says: Quack!");
    }
}
