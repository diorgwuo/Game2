package Game;

import java.util.Objects;

public class Coordinates {
    public final Integer length;
    public final Integer width;

    public Coordinates(Integer length, Integer width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Coordinates that = (Coordinates) o;
        return Objects.equals(length, that.length) && Objects.equals(width, that.width);
    }

    @Override
    public int hashCode() {
        int result = length.hashCode();
        result = 31 * result + width.hashCode();
        return result;
    }
}
