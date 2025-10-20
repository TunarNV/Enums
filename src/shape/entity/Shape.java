package shape.entity;

import shape.enums.ShapeType;
import shape.service.IShape;

public class Shape implements IShape {
    public int numberOfSidesOfTheFigure;

    public double lengthOfOneSide;
  public ShapeType shapeType;

    public Shape(int numberOfSidesOfTheFigure, double lengthOfOneSide) {
        this.numberOfSidesOfTheFigure = numberOfSidesOfTheFigure;
        this.lengthOfOneSide = lengthOfOneSide;
        this.shapeType = ShapeType.fromSides(numberOfSidesOfTheFigure);
    }

    @Override
    public double CalculationOfArea() {
        switch(shapeType) {
            case SQUARE:
                return lengthOfOneSide * lengthOfOneSide;
            case RECTANGLE:
                return lengthOfOneSide * (lengthOfOneSide * 1.5);
            case TRIANGLE:
                return (Math.sqrt(3)/4) * Math.pow(lengthOfOneSide, 2);
            default:
                return 0;
        }
    }

    @Override
    public double CalculationOfPermeter() {
        return numberOfSidesOfTheFigure * lengthOfOneSide;
    }

    @Override
    public String ReturnTheNameOfTheFigure() {
        return (shapeType != null) ? shapeType.name() : "Unknown shape";
    }

    public void printInfo() {
        System.out.println("Shape: " + ReturnTheNameOfTheFigure());
        System.out.println("Sides: " + numberOfSidesOfTheFigure);
        System.out.println("Side length: " + lengthOfOneSide);
        System.out.println("Perimeter: " + CalculationOfPermeter());
        System.out.println("Area: " + CalculationOfArea());
    }
}
