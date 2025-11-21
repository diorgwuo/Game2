package Entity;

import Game.Coordinates;
import Game.Box;
import java.util.List;

public class Herbivore extends Creature {

    public Herbivore(Coordinates coordinates) {
        super(coordinates);
    }

    public void makeMove(Box box) {
        List<Coordinates> path = box.findPathToGrass(coordinates);

        if (path!=null && !path.isEmpty()) {
            Coordinates nextStep = path.get(0);

                if (box.hasGrass(nextStep)) {
                    eat(box, nextStep);
                    box.entitys.remove(this.coordinates);
                    box.creatures.remove(this.coordinates);
                    this.coordinates = nextStep;
                    box.entitys.put(nextStep, this);
                    box.creatures.put(nextStep, this);
                } else if (box.isWalkableToHerbivore(nextStep)) {
                    box.entitys.remove(this.coordinates);
                    box.creatures.remove(this.coordinates);
                    this.coordinates = nextStep;
                    box.entitys.put(nextStep, this);
                    box.creatures.put(nextStep, this);
                }
            }

    }

    private void eat(Box box, Coordinates grassCoordinates) {
        box.entitys.remove(grassCoordinates);
    }
}
