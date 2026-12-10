package loadbalancerproject;

import java.io.*;
import java.net.*;

public class LoadBalancer {

    private static final int[] serverPorts = {5001, 5002};

    private static int currentServer = 0;

    public static void start(int port) {

        try (ServerSocket serverSocket = new ServerSocket(port)) {

            System.out.println("Load Balancer is running on port " + port);

            while (true) {

                Socket clientSocket = serverSocket.accept();

                BufferedReader clientInput = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream())
                );

                PrintWriter clientOutput = new PrintWriter(
                    clientSocket.getOutputStream(), true
                );

                String request = clientInput.readLine();

                int serverPort = serverPorts[currentServer];

                System.out.println("Forwarding request to Server on port " + serverPort);

                currentServer = (currentServer + 1) % serverPorts.length;

                try (
                    Socket serverConnection = new Socket("localhost", serverPort);

                    PrintWriter serverOutput = new PrintWriter(
                        serverConnection.getOutputStream(), true
                    );

                    BufferedReader serverInput = new BufferedReader(
                        new InputStreamReader(serverConnection.getInputStream())
                    )
                ) {

                    serverOutput.println(request);

                    String response = serverInput.readLine();

                    clientOutput.println(response);

                } catch (IOException e) {

                    clientOutput.println("Server connection failed!");

                }

                clientSocket.close();
            }

        } catch (IOException e) {

            System.out.println("Load Balancer Error: " + e.getMessage());

        }
    }
}