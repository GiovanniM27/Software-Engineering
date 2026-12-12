package datastore;

public class DataStoreResponse {

    private final String contents;

    public DataStoreResponse(
            String contents) {

        this.contents = contents;
    }

    public String getContents() {
        return contents;
    }
}