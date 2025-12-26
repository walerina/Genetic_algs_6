package lab5;

import org.uncommons.watchmaker.framework.EvolutionaryOperator;

import java.util.List;
import java.util.Random;

public class MyMutation implements EvolutionaryOperator<double[]> {

    public List<double[]> apply(List<double[]> population, Random random) {

        final double lower = -5.0;
        final double upper =  5.0;

        final double geneMutationProb = 0.4;
        final double noiseScale = 0.5;
        final double individualProb = 0.75;

        // считаем, что лучший индивид — первый (эллитизм); проходимся по каждому индивиду
        for (int idx = 1; idx < population.size(); idx++) {

            if (random.nextDouble() >= individualProb) { // оцениваем вероятность изменения
                continue;
            }

            double[] original = population.get(idx);
            double[] changed = original.clone();

            for (int j = 0; j < changed.length; j++) {

                if (random.nextDouble() <= geneMutationProb) { // с какой-то вероятностью меняем конкретный ген
                    changed[j] += random.nextGaussian() * noiseScale; // меняем с определенным отклонением

                    if (changed[j] < lower) changed[j] = lower; // чтобы оставаться в границах
                    else if (changed[j] > upper) changed[j] = upper;
                }
            }

            population.set(idx, changed);
        }

        return population;
    }
}
