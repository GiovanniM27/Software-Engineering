package networkapi;

public class JobResponse {

    private final boolean success;
    private final String message;

    public JobResponse(
            boolean success,
            String message) {

        this.success = success;
        this.message = message;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }
}