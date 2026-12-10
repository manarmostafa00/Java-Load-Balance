package loadbalancerproject;

import java.io.*;
import java.net.*;
import java.util.Random;

public class Server {

    private static final String[] quotes = {
        "Believe in yourself!",
        "Never give up!",
        "Success comes with hard work!",
        "Every day is a new beginning!",
        "Dream big and work hard!"
    };

    public static void start(int port, String serverName) {

        Random random = new Random();

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            System.out.println(serverName + " is running on port " + port);

            while (true) {

                Socket clientSocket = serverSocket.accept();

                BufferedReader input = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream())
                );

                PrintWriter output = new PrintWriter(
                    clientSocket.getOutputStream(), true
                );

                String request = input.readLine();

                System.out.println(serverName + " received: " + request);

                String quote = quotes[random.nextInt(quotes.length)];

                output.println(serverName + ": " + quote);

                clientSocket.close();
            }

        } catch (IOException e) {
            System.out.println(serverName + " Error: " + e.getMessage());
        }
    }
}