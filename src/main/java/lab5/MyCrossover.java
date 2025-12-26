package lab5;

import org.uncommons.watchmaker.framework.operators.AbstractCrossover;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MyCrossover extends AbstractCrossover<double[]> {

    protected MyCrossover() {
        super(1);
    }

    protected List<double[]> mate(double[] p1, double[] p2, int i, Random random) {
        ArrayList children = new ArrayList();

        int n = p1.length;
        double[] first = new double[n];
        double[] second = new double[n];

        double coef = random.nextDouble();

        for (int k = 0; k < n; k++) {
            double diff = p1[k] - p2[k];

            first[k]  = coef * p1[k] + (1 - coef) * p2[k];
            second[k] = coef * p2[k] + (1 - coef) * p1[k];

            if (first[k] < -5.0) first[k] = -5.0;
            if (first[k] >  5.0) first[k] =  5.0;

            if (second[k] < -5.0) second[k] = -5.0;
            if (second[k] >  5.0) second[k] =  5.0;
        }

        children.add(first);
        children.add(second);
        return children;
    }
}
