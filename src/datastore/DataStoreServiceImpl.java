package datastore;

import java.nio.file.Files;
import java.nio.file.Path;

public class DataStoreServiceImpl {

    public DataStoreResponse readFile(
            DataStoreRequest request) {

        try {

            String contents =
                    Files.readString(
                            Path.of(
                                    request.getFilePath()));

            return new DataStoreResponse(
                    contents);

        } catch (Exception e) {

            return new DataStoreResponse(
                    "");
        }
    }
}