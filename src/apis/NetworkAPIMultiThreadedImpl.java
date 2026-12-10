package apis;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class NetworkAPIMultiThreadedImpl implements NetworkAPIInterface {

    private static final int MAX_THREADS = 4;

    private final ConceptualAPIInterface conceptualApi;
    private final ProcessAPIInterface processApi;

    public NetworkAPIMultiThreadedImpl(
            ConceptualAPIInterface conceptualApi,
            ProcessAPIInterface processApi) {

        this.conceptualApi = conceptualApi;
        this.processApi = processApi;
    }

    @Override
    public JobConfiguration configureJob(
            InputSource input,
            OutputSource output,
            Delimiters delimiters) {

        if (input == null ||
                output == null ||
                delimiters == null) {

            return new JobConfigurationImpl();
        }

        try {

            IntegerStream stream =
                    processApi.readInput(input);

            int[] values =
                    stream.getValues();

            ExecutorService pool =
                    Executors.newFixedThreadPool(MAX_THREADS);

            List<Future<ComputationResult>> futures =
                    new ArrayList<>();

            for (int value : values) {

                futures.add(
                        pool.submit(() ->
                                conceptualApi.compute(
                                        new ComputationInput(value))));
            }

            StringBuilder outputBuilder =
                    new StringBuilder();

            for (int i = 0; i < futures.size(); i++) {

                ComputationResult result =
                        futures.get(i).get();

                outputBuilder.append(
                        result.getFormattedResult());

                if (i < futures.size() - 1) {
                    outputBuilder.append(
                            delimiters.getResultDelimiter());
                }
            }

            pool.shutdown();

            processApi.writeOutput(
                    output,
                    new IntegerStreamResult(
                            outputBuilder.toString()));

        } catch (Exception e) {
            // Do not allow exceptions to escape API boundary
        }

        return new JobConfigurationImpl();
    }
}