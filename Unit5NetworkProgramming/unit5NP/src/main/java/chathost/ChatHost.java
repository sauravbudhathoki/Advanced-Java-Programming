package chathost;

import java.io.*;
import java.net.*;

public class ChatHost {

    private static final int PORT_NUM = 6789;

    public static void main(String[] args) {
        System.out.println("[Host] Booting on port " + PORT_NUM + "...");
        try (ServerSocket listener = new ServerSocket(PORT_NUM);
             Socket peer = listener.accept();
             BufferedReader in  = new BufferedReader(new InputStreamReader(peer.getInputStream()));
             PrintWriter   out  = new PrintWriter(peer.getOutputStream(), true);
             BufferedReader cli = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("[Host] Peer connected: " + peer.getInetAddress());

            while (true) {
                String incoming = in.readLine();
                if (incoming == null || incoming.equalsIgnoreCase("quit")) {
                    System.out.println("[Host] Peer disconnected.");
                    break;
                }
                System.out.println("[Peer] " + incoming);

                System.out.print("[You] ");
                String reply = cli.readLine();
                out.println(reply);
                if (reply.equalsIgnoreCase("quit")) break;
            }
        } catch (IOException ex) {
            System.err.println("Host error: " + ex.getMessage());
        }
    }
}
