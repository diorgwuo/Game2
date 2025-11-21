package Game;

import Entity.Entity;

import java.util.Scanner;

public class BoardRenderConsole {

    private final int lengthBox;
    private final int widthBox;

    public BoardRenderConsole(int lengthBox, int widthBox) {
        this.lengthBox = lengthBox;
        this.widthBox = widthBox;
    }

    public void renderBoard(Box box) {

        for (int i = 0; i < lengthBox; i++) {
            String line = "";
            for (int j = 0; j < widthBox; j++) {
                Coordinates coordinates = new Coordinates(i, j);
                if (box.isSquareEmpty(coordinates)) {
                    line += "\u2B1B";
                } else {
                    line += getEntitySprite(box.getEntity(coordinates));
                }
            }
            System.out.println(line);
        }
        System.out.println();
    }

    public String getEntitySprite(Entity entity) {
        String line = selectUnicodeSpriteForEntity(entity);
        return line;
    }

    public String selectUnicodeSpriteForEntity(Entity entity) {
        switch (entity.getClass().getSimpleName()) {
            case "Herbivore":
                return "\uD83D\uDC2E";
            case "Predator":
                return "\uD83D\uDC79";
            case "Grass":
                return "\uD83C\uDF3F";
        }
        return null;
    }

    
}
