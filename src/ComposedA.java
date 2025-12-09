public class ComposedA {
    public String name = "composedA";

    public void doSomething() {
        System.out.println("doing something");
    }
}

class ComposedB {
    public ComposedA composedA = new ComposedA();
    public String passport = "im passported";

    public void doNext() {
        System.out.println("doing next");
    }
}
