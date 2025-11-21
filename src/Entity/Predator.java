package Entity;

import Game.Box;
import Game.Coordinates;

import java.util.List;

public class Predator extends Creature {

    public Predator(Coordinates coordinates) {
        super(coordinates);
    }

    @Override
    public void makeMove(Box box) {
        List<Coordinates> path = box.findPathToHerbivore(coordinates);

        if (path != null && !path.isEmpty()) {
            Coordinates nextStep = path.get(0);
            if (box.isWalkableToPredator(nextStep)) {
                if (box.hasHerbivore(nextStep)) {
                    box.entitys.remove(nextStep);
                    box.creatures.remove(nextStep);
                }

                box.entitys.remove(coordinates);
                box.creatures.remove(coordinates);
                coordinates = nextStep;
                box.entitys.put(coordinates, this);
                box.creatures.put(coordinates, this);
            }
        }
    }
}
