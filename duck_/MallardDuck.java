package duck_;

import flybehavior_.*;
import quackbehavior_.*;

public class MallardDuck extends Duck {
    public MallardDuck() {
        flyBehavior = new FlyWithWings();
        quackBehavior = new Quack();
    }
}