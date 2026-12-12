package networkapi;

import apis.ConceptualAPIImpl;
import apis.ConceptualAPIInterface;
import apis.Delimiters;
import apis.FileInputSource;
import apis.FileOutputSource;
import apis.NetworkAPIMultiThreadedImpl;
import apis.ProcessAPIImpl;
import apis.ProcessAPIInterface;
import datastore.RemoteProcessAPI;

public class NetworkApiServiceImpl {

    public JobResponse runJob(
            JobRequest request) {

        try {

            ProcessAPIInterface processApi =
                    new RemoteProcessAPI();

            ConceptualAPIInterface conceptualApi =
                    new ConceptualAPIImpl(
                            processApi);

            NetworkAPIMultiThreadedImpl api =
                    new NetworkAPIMultiThreadedImpl(
                            conceptualApi,
                            processApi);

            api.configureJob(
                    new FileInputSource(
                            request.getInputFile()),
                    new FileOutputSource(
                            request.getOutputFile()),
                    new Delimiters(
                            request.getDelimiter(),
                            request.getDelimiter()));

            return new JobResponse(
                    true,
                    "Job completed successfully");

        } catch (Exception e) {

            return new JobResponse(
                    false,
                    e.getMessage());
        }
    }
}