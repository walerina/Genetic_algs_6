package lab5;

import org.uncommons.watchmaker.framework.factories.AbstractCandidateFactory;

import java.util.Random;

public class MyFactory extends AbstractCandidateFactory<double[]> {

    private int dimension;

    public MyFactory(int dimension) {
        this.dimension = dimension;
    }

    public double[] generateRandomCandidate(Random random) {
        double[] solution = new double[dimension];

        final double left = -5.0;
        final double right = 5.0;
        final double width = right - left;

        for (int k = 0; k < solution.length; k++) {
            solution[k] = left + width * random.nextDouble();
        }

        return solution;
    }
}
