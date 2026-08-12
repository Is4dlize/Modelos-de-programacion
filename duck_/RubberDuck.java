package duck_;

import flybehavior_.*;
import quackbehavior_.*;

public class RubberDuck extends Duck {
    public RubberDuck() {
        flyBehavior = new NoFly();
        quackBehavior = new Squeak();
    }
}