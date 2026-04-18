package edu.sdccd.cisc191;

class Circle extends Shape implements Measurable {

    private double radius;

    Circle(String name, double radius) {
        super(name);

        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be greater than 0");
        }

        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    @Override
    public double area() {
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Circle other)) return false;

        return Double.compare(this.radius, other.radius) == 0
                && this.name.equals(other.name);
    }

    @Override
    public String toString() {
        return "Circle{name='" + name + "', radius=" + radius + "}";
    }
}