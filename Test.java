import duck_.DuckDecoy;
import duck_.MallardDuck;
import duck_.RubberDuck;

public class Test {
    public static void main(String[] args) {
        duck_.MallardDuck mallard = new MallardDuck();
        mallard.performFly();
        mallard.performQuack();

        duck_.RubberDuck rubber = new RubberDuck();
        rubber.performFly();
        rubber.performQuack();

        duck_.DuckDecoy decoy = new DuckDecoy();
        decoy.performFly();
        decoy.performQuack();

    }
}