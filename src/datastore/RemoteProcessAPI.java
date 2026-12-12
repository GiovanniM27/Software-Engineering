package datastore;

import apis.InputSource;
import apis.IntegerStream;
import apis.IntegerStreamResult;
import apis.OutputSource;
import apis.ProcessAPIInterface;

public class RemoteProcessAPI
        implements ProcessAPIInterface {

    private final DataStoreServiceImpl dataStore;

    public RemoteProcessAPI() {
        dataStore =
                new DataStoreServiceImpl();
    }

    @Override
    public IntegerStream readInput(
            InputSource source) {

        return dataStore.readInput(
                source);
    }

    @Override
    public void writeOutput(
            OutputSource destination,
            IntegerStreamResult result) {

        dataStore.writeOutput(
                destination,
                result);
    }
}