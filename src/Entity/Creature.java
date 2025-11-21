package Entity;

import Game.Box;
import Game.Coordinates;

public abstract class Creature extends Entity {
    private int speed;
    private int health;

    public Creature(Coordinates coordinates) {
        super(coordinates);
    }

    public abstract void makeMove(Box box);
}
