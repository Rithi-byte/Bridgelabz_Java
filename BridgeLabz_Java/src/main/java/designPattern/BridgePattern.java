package designPattern;

/*
 * 7. Bridge Pattern
 *
 * Separate an abstraction (Shape) from its implementation (Color) so both can
 * change independently.
 *  1. Create Color interface.
 *  2. Implement Red and Blue classes.
 *  3. Create abstract Shape class holding Color reference.
 *  4. Implement Circle and Square shapes.
 *  5. Combine shapes and colors at runtime.
 */
public class BridgePattern {

    // Implementation side of the bridge
    interface Color {
        String applyColor();
    }

    static class Red implements Color {
        @Override
        public String applyColor() {
            return "Red";
        }
    }

    static class Blue implements Color {
        @Override
        public String applyColor() {
            return "Blue";
        }
    }

    // Abstraction side: every shape holds a Color (the "bridge")
    static abstract class Shape {
        protected final Color shapeColor;

        Shape(Color shapeColor) {
            this.shapeColor = shapeColor;
        }

        abstract void draw();
    }

    static class Circle extends Shape {
        Circle(Color shapeColor) {
            super(shapeColor);
        }

        @Override
        void draw() {
            System.out.println("Drawing a Circle filled with " + shapeColor.applyColor());
        }
    }

    static class Square extends Shape {
        Square(Color shapeColor) {
            super(shapeColor);
        }

        @Override
        void draw() {
            System.out.println("Drawing a Square filled with " + shapeColor.applyColor());
        }
    }

    public static void main(String[] args) {
        // Any shape can be paired with any color at runtime
        Shape[] coloredShapes = {
                new Circle(new Red()), new Circle(new Blue()),
                new Square(new Red()), new Square(new Blue())
        };
        for (Shape coloredShape : coloredShapes) {
            coloredShape.draw();
        }
    }
}