package networkapi;

public class JobRequest {

    private final String inputFile;
    private final String outputFile;
    private final String delimiter;

    public JobRequest(
            String inputFile,
            String outputFile,
            String delimiter) {

        this.inputFile = inputFile;
        this.outputFile = outputFile;
        this.delimiter = delimiter;
    }

    public String getInputFile() {
        return inputFile;
    }

    public String getOutputFile() {
        return outputFile;
    }

    public String getDelimiter() {
        return delimiter;
    }
}