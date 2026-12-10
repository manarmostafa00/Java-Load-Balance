package loadbalancerproject;

public class Main {

    public static void main(String[] args) {

        // Start Server 1
        new Thread(() -> Server.start(5001, "Server-1")).start();

        // Start Server 2
        new Thread(() -> Server.start(5002, "Server-2")).start();

        // Start Load Balancer
        new Thread(() -> LoadBalancer.start(8080)).start();

        System.out.println("All servers are starting...");
    }
}