package Del2Malerberegener;

import java.awt.*;
import java.text.DecimalFormat;

public class Main {
    static void main() {
PaintCalculator paintCalculator = new PaintCalculator();
        DecimalFormat format = new DecimalFormat("#.00");

        PaintJob paintjob = new PaintJob("Soveværelse");

        paintjob.addSurface(new Rectangle(5, 2.5, "Nord væg"));
        paintjob.addSurface(new Rectangle(4, 2.5, "Vest væg"));
        paintjob.addSurface(new Rectangle(5, 2.5, "Loft"));

        paintjob.addDeduction(new Rectangle(1, 2.2, "Dør"));
        paintjob.addDeduction(new Circle(0.8,"Rundt vindue"));
        paintjob.addDeduction(new Triangle(1, 0.5, 0.5, "Kunst på væg"));

        paintjob.printSummary();

        double amountNeeded = paintCalculator.calculatePaint(paintjob.getPaintableArea(), 12);
        System.out.println("You would need " + format.format(amountNeeded) + " liters cover this area");
    }
}