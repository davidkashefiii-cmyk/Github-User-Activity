
import java.net.URI;
import java.net.http.*;
import java.util.Scanner;
import java.io.IOException;

public class Main {

    public static void main(String[] args)
            throws IOException, InterruptedException {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter GitHub username: ");
        String username = scanner.nextLine().trim();

        HttpClient client = HttpClient.newHttpClient();

        String url = "https://api.github.com/users/" + username;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("Status: " + response.statusCode());
        System.out.println(response.body());
    }
}
