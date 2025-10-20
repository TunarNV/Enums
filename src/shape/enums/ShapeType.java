package shape.enums;

import java.awt.*;

public enum ShapeType {
    TRIANGLE(3),
    SQUARE(4),
    RECTANGLE(4);

    private final int sides;
    ShapeType(int sides) {
        this.sides = sides;
    }
    public int getSides(){
        return sides ;
    }
    public static ShapeType fromSides(int n) {
        for (ShapeType type : ShapeType.values()) {
            if (type.getSides() == n) {
                return type;
            }
        }
        return null;
    }
}
