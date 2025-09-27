class TurkeyAdapter implements Bird {
    private Turkey turkey;
    public TurkeyAdapter(Turkey turkey) {
        this.turkey = turkey;
    }

    @Override
    public void fly() {
        turkey.fly();
    }

    @Override
    public void makeSound() {
        turkey.gobble();
    }
}
