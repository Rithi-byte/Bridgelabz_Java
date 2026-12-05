package designPattern;

/*
 * 2. Factory Method Pattern
 *
 * Let a factory decide which object to create, based on input.
 *  1. Create an interface Shape with draw().
 *  2. Create Circle and Rectangle classes implementing Shape.
 *  3. Create ShapeFactory class.
 *  4. Add static method getShape(String type).
 *  5. Return appropriate object based on input.
 *  6. Call factory method from main class.
 */
public class FactoryMethodPattern {

    // Common type for every shape the factory can create
    interface Shape {
        void draw();
    }

    // Concrete shape: circle
    static class Circle implements Shape {
        @Override
        public void draw() {
            System.out.println("Drawing a Circle");
        }
    }

    // Concrete shape: rectangle
    static class Rectangle implements Shape {
        @Override
        public void draw() {
            System.out.println("Drawing a Rectangle");
        }
    }

    // Decides which Shape to create, so the client never uses "new" directly
    static class ShapeFactory {
        public static Shape getShape(String shapeType) {
            if (shapeType == null) {
                throw new IllegalArgumentException("Shape type cannot be null");
            }
            switch (shapeType.trim().toUpperCase()) {
                case "CIRCLE":
                    return new Circle();
                case "RECTANGLE":
                    return new Rectangle();
                default:
                    throw new IllegalArgumentException("Unknown shape type: " + shapeType);
            }
        }
    }

    public static void main(String[] args) {
        String[] requestedShapes = {"circle", "RECTANGLE", "triangle"};

        // The client only knows the Shape interface
        for (String shapeType : requestedShapes) {
            try {
                Shape createdShape = ShapeFactory.getShape(shapeType);
                createdShape.draw();
            } catch (IllegalArgumentException invalidShape) {
                System.out.println("Error: " + invalidShape.getMessage());
            }
        }
    }
}