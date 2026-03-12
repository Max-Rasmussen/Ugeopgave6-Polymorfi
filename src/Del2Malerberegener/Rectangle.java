package Del2Malerberegener;

public class Rectangle implements Shape {

    double width ;
    double height;
    private String wall;


    Rectangle(double width, double height, String wall) {
        this.width = width;
        this.height = height;
        this.wall = wall;
    }

    public double getArea() {
        return width * height;
    }


    public double getPerimeter() {
        return 2*(width + height);
    }

    public String getVariables(){
        return width + " " + height;
    }

    @Override
    public String getName() {
        return wall;
    }

    @Override
    public String getType() {
        return "Rectangle";
    }
}
