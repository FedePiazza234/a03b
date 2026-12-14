
import java.util.HashSet;
import java.util.Set;

public class LogicImpl implements Logic {

    private static final int MAX_CELLS = 4;
    private static final int SQUARE_SIZE = 3;
    private final Set<Position> selected = new HashSet<>();

    @Override
    public boolean hit(Position pos) {
        if (this.isOver() || this.selected.contains(pos)) {
            return false;
        }
        Set<Position> candidate = new HashSet<>(this.selected);
        candidate.add(pos);

        if (this.fitsIn3x3(candidate)) {
            this.selected.add(pos);
            return true;
        }
        return false; //ignora il click se esce dal 3x3
    }

    @Override
    public boolean isDisabled(Position pos) {
        if (!this.isOver()) {
            return false;
        }
        int minX = getMinX(this.selected);
        int maxX = getMaxX(this.selected);
        int minY = getMinY(this.selected);
        int maxY = getMaxY(this.selected);

        return pos.x() >= minX && pos.x() <= maxX
                && pos.y() >= minY && pos.y() <= maxY;
    }

    @Override
    public boolean isOver() {
        return this.selected.size() == MAX_CELLS;
    }

    private boolean fitsIn3x3(Set<Position> positions) {
        int width = getMaxX(positions) - getMinX(positions);
        int height = getMaxY(positions) - getMinY(positions);
        return width < SQUARE_SIZE && height < SQUARE_SIZE;
    }

    private int getMinX(Set<Position> positions) {
        int min = Integer.MAX_VALUE;
        for (Position p : positions) {
            if (p.x() < min) {
                min = p.x();
            }
        }
        return min;
    }

    private int getMaxX(Set<Position> positions) {
        int max = Integer.MIN_VALUE;
        for (Position p : positions) {
            if (p.x() > max) {
                max = p.x();
            }
        }
        return max;
    }

    private int getMinY(Set<Position> positions) {
        int min = Integer.MAX_VALUE;
        for (Position p : positions) {
            if (p.y() < min) {
                min = p.y();
            }
        }
        return min;
    }

    private int getMaxY(Set<Position> positions) {
        int max = Integer.MIN_VALUE;
        for (Position p : positions) {
            if (p.y() > max) {
                max = p.y();
            }
        }
        return max;
    }
}
