package Game;

import java.util.*;

import Entity.*;

public class Box {
    public HashMap<Coordinates, Entity> entitys = new HashMap<>();
    public HashMap<Coordinates, Creature> creatures = new HashMap();

    private int lengthBox;
    private int widthBox;

    public void setEntity(Coordinates coordinates, Entity entity) {
        entity.coordinates = coordinates;
        entitys.put(coordinates,entity);
    }

    public void setupDefaultEntityPosition(int lengthBox,int widthBox) {
        Random random = new Random();
        this.lengthBox = lengthBox;
        this.widthBox = widthBox;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Сколько травоядных?");
        int herbivoreCount = scanner.nextInt();

        System.out.println("Сколько монстров?");
        int predatorCount = scanner.nextInt();


        for (int i=0; i<herbivoreCount; i++) {
            int randomLength = random.nextInt(lengthBox);
            int randomWidth = random.nextInt(widthBox);
            Coordinates coordinates = new Coordinates(randomLength, randomWidth);
            while (!isSquareEmpty(coordinates)) {
                randomLength = random.nextInt(lengthBox);
                randomWidth = random.nextInt(widthBox);
                coordinates = new Coordinates(randomLength, randomWidth);
            } Herbivore herbivore = new Herbivore(coordinates);
            setEntity(coordinates, herbivore);
            creatures.put(coordinates, herbivore);
        }

        for (int i=0; i<predatorCount; i++) {
            int randomLength = random.nextInt(lengthBox);
            int randomWidth = random.nextInt(widthBox);
            Coordinates coordinates = new Coordinates(randomLength, randomWidth);
            while (!isSquareEmpty(coordinates)) {
                randomLength = random.nextInt(lengthBox);
                randomWidth = random.nextInt(widthBox);
                coordinates = new Coordinates(randomLength, randomWidth);
            } Predator predator = new Predator(coordinates);
            setEntity(coordinates, predator);
            creatures.put(coordinates, predator);
        }

        for (int i=0; i<5; i++) {
            int randomLength = random.nextInt(lengthBox);
            int randomWidth = random.nextInt(widthBox);
            Coordinates coordinates = new Coordinates(randomLength, randomWidth);
            while (!isSquareEmpty(coordinates)) {
                randomLength = random.nextInt(lengthBox);
                randomWidth = random.nextInt(widthBox);
                coordinates = new Coordinates(randomLength, randomWidth);
            } setEntity(coordinates, new Grass(coordinates));
        }
    }

    public void move() {

        Random random = new Random();

        while (hasSomeGrass()) {
            int randomLength = random.nextInt(lengthBox);
            int randomWidth = random.nextInt(widthBox);
            Coordinates coordinates = new Coordinates(randomLength, randomWidth);
            while (!isSquareEmpty(coordinates)) {
                randomLength = random.nextInt(lengthBox);
                randomWidth = random.nextInt(widthBox);
                coordinates = new Coordinates(randomLength, randomWidth);
            } setEntity(coordinates, new Grass(coordinates));
        }

        List<Creature> allCreatures = new ArrayList<>(creatures.values());

        for (Creature creature : allCreatures) {
            if (creature instanceof Predator && creatures.containsValue(creature)) {
                creature.makeMove(this);
            }
        }

        for (Creature creature : allCreatures) {
            if (creature instanceof Herbivore && creatures.containsValue(creature)) {
                creature.makeMove(this);
            }
        }
    }

    public Entity getEntity(Coordinates coordinates) {
        return entitys.get(coordinates);
    }

    public List<Coordinates> findPathToHerbivore(Coordinates start) {
        int [][] directions = {{1,0},{0,1},{-1,0},{0,-1}};

        Queue<Coordinates> queue = new LinkedList<>();
        queue.add(start);

        Map<Coordinates, Coordinates> cameFrom = new HashMap<>();
        cameFrom.put(start, null);

        while (!queue.isEmpty()) {
            Coordinates current = queue.poll(); // Берем первую клетку из очереди

            // Проверяем все 4 направления от текущей клетки
            for (int[] dir : directions) {
                // Вычисляем координаты соседней клетки
                int newLength = current.length + dir[0];
                int newWidth = current.width + dir[1];
                Coordinates neighbor = new Coordinates(newLength, newWidth);

                if (newLength < 0 || newLength >= lengthBox || newWidth < 0 || newWidth >= widthBox) {
                    continue;
                }
                // Пропускаем непроходимые клетки
                if (!isWalkableToPredator(neighbor)) {
                    continue;
                }

                // Если эту клетку еще не посещали
                if (!cameFrom.containsKey(neighbor)) {
                    // Запоминаем, откуда пришли в эту клетку
                    cameFrom.put(neighbor, current);

                    if (hasHerbivore(neighbor)) {
                        return reconstructPath(cameFrom, start, neighbor);
                    }

                    // Добавляем соседа в очередь для дальнейшего исследования
                    queue.add(neighbor);
                }
            }
        }

        return new ArrayList<>();
    }

    public List<Coordinates> findPathToGrass(Coordinates start) {
        int [][] directions = {{1,0},{0,1},{-1,0},{0,-1}};

        Queue<Coordinates> queue = new LinkedList<>();
        queue.add(start);

        Map<Coordinates, Coordinates> cameFrom = new HashMap<>();
        cameFrom.put(start, null);

        while (!queue.isEmpty()) {
            Coordinates current = queue.poll(); // Берем первую клетку из очереди

            // Проверяем все 4 направления от текущей клетки
            for (int[] dir : directions) {
                // Вычисляем координаты соседней клетки
                int newLength = current.length + dir[0];
                int newWidth = current.width + dir[1];
                Coordinates neighbor = new Coordinates(newLength, newWidth);

                if (newLength < 0 || newLength >= lengthBox || newWidth < 0 || newWidth >= widthBox) {
                    continue;
                }

                // Пропускаем непроходимые клетки
                if (!isWalkableToHerbivore(neighbor)) {
                    continue;
                }

                // Если эту клетку еще не посещали
                if (!cameFrom.containsKey(neighbor)) {
                    // Запоминаем, откуда пришли в эту клетку
                    cameFrom.put(neighbor, current);

                    // Если нашли траву - УРА! Восстанавливаем путь
                    if (hasGrass(neighbor)) {
                        return reconstructPath(cameFrom, start, neighbor);
                    }

                    // Добавляем соседа в очередь для дальнейшего исследования
                    queue.add(neighbor);
                }
            }
        }

        return new ArrayList<>(); // Путь не найден
    }

    private List<Coordinates> reconstructPath(Map<Coordinates, Coordinates> cameFrom,
                                              Coordinates start, Coordinates goal) {
        List<Coordinates> path = new ArrayList<>();
        Coordinates current = goal;  // Начинаем с цели (травы)

        // Двигаемся назад по цепочке "родителей"
        while (current != null && !current.equals(start)) {
            path.add(current);           // Добавляем текущую клетку в путь
            current = cameFrom.get(current); // Переходим к родительской клетке
        }

        // Разворачиваем путь, так как мы шли от цели к старту
        Collections.reverse(path);
        return path;
    }

    public boolean isWalkableToHerbivore(Coordinates coordinates) {
        return isSquareEmpty(coordinates) || hasGrass(coordinates);
    }

    public boolean isWalkableToPredator(Coordinates coordinates) {
        return isSquareEmpty(coordinates) || hasHerbivore(coordinates);
    }


    public boolean hasHerbivore(Coordinates coordinates) {
        Entity entity = entitys.get(coordinates);
        return entity != null && "Herbivore".equals(entity.getClass().getSimpleName());
    }


    public boolean hasGrass(Coordinates coordinates) {
        Entity entity = entitys.get(coordinates);
        return entity != null && "Grass".equals(entity.getClass().getSimpleName());
    }

    public boolean isSquareEmpty(Coordinates coordinates) {
        return !entitys.containsKey(coordinates);
    }

    public boolean hasGrassRemaining() {
        return entitys.values().stream()
                .anyMatch(entity -> entity instanceof Grass);
    }

    public boolean hasHerbivoreRemaining() {
        return entitys.values().stream()
                .anyMatch(entity -> entity instanceof Herbivore);
    }

    public boolean hasSomeGrass() {
        int countGrass = 0;
        for (Map.Entry entry : entitys.entrySet()) {
            if (entry.getValue() instanceof Grass) {
                countGrass++;
            }
        }
        return countGrass<3;

    }
}
