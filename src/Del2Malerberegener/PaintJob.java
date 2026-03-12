package Del2Malerberegener;

import java.text.DecimalFormat;
import java.util.ArrayList;

public class PaintJob {

    private String name;
    ArrayList<Shape> surfaces = new ArrayList<>();
    ArrayList<Shape> deductions = new ArrayList<>();
    DecimalFormat format = new DecimalFormat("#.00");

    public PaintJob(String name){
        this.name = name;
    }

    public void addSurface(Shape s){
        surfaces.add(s);
    }

    public void addDeduction(Shape s){
        deductions.add(s);
    }

    public double getTotalSurface(){
        double totalSurface = 0;
        for(Shape s: surfaces){
            totalSurface += s.getArea();
        }
        return totalSurface;
    }

    public double getTotalDeductions(){
        double totalDeductionArea = 0;
        for (Shape s : deductions){
            totalDeductionArea += s.getArea();
        }
        return totalDeductionArea;
    }

    public double getPaintableArea(){
        return getTotalSurface() - getTotalDeductions();
    }

    public void printSummary(){
        System.out.println("=== Malerberegner: " + name + " ===");
        System.out.println("Overflader:");
        for(Shape s: surfaces){
            System.out.println(s.getName() + ":         " + s.getType() + ": " + s.getVariables() + " = " + format.format(s.getArea()) + " m²");
        }
        System.out.println("Total:          " + format.format(getTotalSurface()) + " m²");
        System.out.println();
        System.out.println("Fradrag: ");
        for(Shape s: deductions){
            System.out.println(s.getName() + ":         " + s.getType() + ": " + s.getVariables() + " = " + format.format(s.getArea()) + " m²");
        }
        System.out.println("Total:          " + format.format(getTotalDeductions()) + " m²");
        System.out.println();
        System.out.println("Skal males: " + format.format(getPaintableArea()) + " m²");
    }
}
