package datastore;

public class DataStoreRequest {

    private final String filePath;

    public DataStoreRequest(
            String filePath) {

        this.filePath = filePath;
    }

    public String getFilePath() {
        return filePath;
    }
}