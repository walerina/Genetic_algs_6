package lab5;

import org.uncommons.maths.random.Probability;
import org.uncommons.watchmaker.framework.*;
import org.uncommons.watchmaker.framework.islands.IslandEvolution;
import org.uncommons.watchmaker.framework.islands.IslandEvolutionObserver;
import org.uncommons.watchmaker.framework.islands.RingMigration;
import org.uncommons.watchmaker.framework.operators.EvolutionPipeline;
import org.uncommons.watchmaker.framework.selection.TournamentSelection;
import org.uncommons.watchmaker.framework.termination.GenerationCount;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class IslandsAlg {

    public static void main(String[] args) {

        int dimension = 50;
        int complexity = 1;

        int populationSize = 20;
        int numIslands = 5;
        int migrants = 5;

        int generations = 100;
        int epochLen = 50;

        int elite = 1;

        double tournProb = 0.9;

        Random masterRng = new Random();

        CandidateFactory<double[]> factory = new MyFactory(dimension);
        List<EvolutionaryOperator<double[]>> ops = new ArrayList<>();
        ops.add(new MyCrossover());
        ops.add(new MyMutation());
        EvolutionPipeline<double[]> pipeline = new EvolutionPipeline<>(ops);

        SelectionStrategy<Object> selection = new TournamentSelection(new Probability(tournProb));
        FitnessEvaluator<double[]> evaluator = new MultiFitnessFunction(dimension, complexity);


        List<EvolutionEngine<double[]>> engines = new ArrayList<>();
        for (int i = 0; i < numIslands; i++) {
            Random islandRng = new Random(masterRng.nextLong());

            EvolutionEngine<double[]> islandEngine = new SteadyStateEvolutionEngine<>(
                    factory,
                    pipeline,
                    evaluator,
                    selection,
                    populationSize,
                    false,
                    islandRng
            );

            engines.add(islandEngine);
        }

        IslandEvolution<double[]> islandModel =
                new IslandEvolution<>(engines, new RingMigration(), evaluator.isNatural(), masterRng);

        islandModel.addEvolutionObserver(new IslandEvolutionObserver() {
            @Override
            public void populationUpdate(PopulationData data) {
                System.out.println("Epoch " + data.getGenerationNumber()
                        + " | global best = " + data.getBestCandidateFitness());
            }

            @Override
            public void islandPopulationUpdate(int island, PopulationData data) {
                System.out.println("Island " + island
                        + " | Gen " + data.getGenerationNumber()
                        + " | best = " + data.getBestCandidateFitness());
            }
        });

        TerminationCondition terminate = new GenerationCount(generations);

        long t0 = System.nanoTime();
        islandModel.evolve(
                populationSize,
                elite,
                epochLen,
                migrants,
                terminate
        );
        long t1 = System.nanoTime();
        System.out.println("TIME (sec): " + (t1 - t0) / 1e9);
    }
}
