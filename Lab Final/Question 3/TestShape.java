abstract class Shape {
    abstract double area();
}

interface Drawable {
    void draw();
}

class Circle extends Shape implements Drawable {
    double r = 5;
    double area() {
        return Math.PI * r * r;
    }
    public void draw() {
        System.out.println("Circle");
    }
}

class Rectangle extends Shape implements Drawable {
    double l = 4, b = 6;
    double area() {
        return l * b;
    }
    public void draw() {
        System.out.println("Rectangle");
    }
}
