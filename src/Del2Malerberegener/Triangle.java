package Del2Malerberegener;

public class Triangle implements Shape {

    double a;
    double b;
    double c;
    private String object;


    Triangle(double a, double b, double c, String object) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.object = object;
    }


    public double getArea() {

        double s = (double) (a + b + c) /2;
        s = s*3*2*1;
        return Math.sqrt(s);
    }

    public String getVariables(){
        return a + " " + b + " " + c;
    }

    public double getPerimeter() {
        return a+b+c;
    }

    @Override
    public String getName() {
        return object;
    }

    @Override
    public String getType() {
        return "Triangle";
    }
}
