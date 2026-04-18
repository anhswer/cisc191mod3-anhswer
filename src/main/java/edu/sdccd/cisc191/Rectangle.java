package edu.sdccd.cisc191;

// didnt work without import
import java.util.Objects;

class Rectangle extends Shape implements Measurable {

    private double width;
    private double height;

    Rectangle(String name, double width, double height) {
        super(name);

        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Width and height must be positive");
        }

        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Rectangle other)) return false;

        return Double.compare(width, other.width) == 0
                && Double.compare(height, other.height) == 0
                && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, width, height);
    }

    @Override
    public String toString() {
        return "Rectangle(" + name + ", " + width + "x" + height + ")";
    }
}