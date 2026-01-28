// Factory Design Pattern
// Create interface
interface Shape {
    void draw();
}

// Create concrete classes
class Circle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle implements Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

// Create Factory class
class ShapeFactory {

    // Factory method
    public static Shape getShape(String shapeType) {

        if (shapeType == null) {
            return null;
        }

        if (shapeType.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
            return new Rectangle();
        }

        return null;
    }
}

// Main class
public class Question14 {

    public static void main(String[] args) {

        // Create Circle object using factory
        Shape shape1 = ShapeFactory.getShape("CIRCLE");
        shape1.draw();

        // Create Rectangle object using factory
        Shape shape2 = ShapeFactory.getShape("RECTANGLE");
        shape2.draw();
    }
}
