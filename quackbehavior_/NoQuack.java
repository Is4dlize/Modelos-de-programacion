package quackbehavior_;

public class NoQuack implements QuackBehavior {
    @Override
    public void quack() {
        System.out.println("zzz");
    }
}