package networkapi;

public class ComputeServer {

    public static void main(String[] args) {

        NetworkApiServiceImpl service =
                new NetworkApiServiceImpl();

        System.out.println(
                "Compute Server Started");
    }
}