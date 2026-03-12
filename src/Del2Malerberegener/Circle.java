package Del2Malerberegener;

public class Circle implements Shape {

    private double radius;
    private String object;


    Circle(double radius, String object) {
        this.radius = radius;
        this.object = object;
    }


    public String getVariables(){
        return "" + radius;
    }

    public double getArea() {
        return 3.14 * (radius * radius);
    }


    public double getPerimeter() {
        return 2 * 3.14 * radius;
    }

    @Override
    public String getName() {
        return object;
    }

    @Override
    public String getType() {
        return "Circle";
    }
}
