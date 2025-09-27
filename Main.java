public class Main {
    public static void main(String[] args) {
        Duck duck = new Duck();
        Turkey turkey = new Turkey();
        
        System.out.println("Duck:");
        testBird(duck);

        System.out.println("\nTurkey:");
        Bird turkeyAdapter = new TurkeyAdapter(turkey);
        testBird(turkeyAdapter);
    }

    public static void testBird(Bird bird) {
        bird.fly();
        bird.makeSound();
    }
}
