package duck_;

import flybehavior_.*;
import quackbehavior_.*;

public class DuckDecoy extends Duck {
    public DuckDecoy() {
        flyBehavior = new FlyRocketPowered();
        quackBehavior = new NoQuack();
    }
}