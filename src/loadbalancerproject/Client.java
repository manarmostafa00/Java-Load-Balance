package loadbalancerproject;

import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {

        try (
            Socket socket = new Socket("localhost", 8080);

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in)
            )
        ) {

            System.out.println("Connected to Load Balancer!");

            System.out.print("Enter your request: ");

            String request = keyboard.readLine();

            output.println(request);

            String response = input.readLine();

            System.out.println("Response: " + response);

        } catch (IOException e) {

            System.out.println("Client Error: " + e.getMessage());

        }
    }
}