package chathost;

import java.io.*;
import java.net.*;

public class ChatPeer {

    private static final String HOST_ADDR = "localhost";
    private static final int    PORT_NUM  = 6789;

    public static void main(String[] args) {
        System.out.println("[Peer] Dialing " + HOST_ADDR + ":" + PORT_NUM + "...");
        try (Socket sock      = new Socket(HOST_ADDR, PORT_NUM);
             BufferedReader in  = new BufferedReader(new InputStreamReader(sock.getInputStream()));
             PrintWriter   out  = new PrintWriter(sock.getOutputStream(), true);
             BufferedReader cli = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.println("[Peer] Connected.");

            while (true) {
                System.out.print("[You] ");
                String outgoing = cli.readLine();
                out.println(outgoing);
                if (outgoing.equalsIgnoreCase("quit")) break;

                String response = in.readLine();
                if (response == null || response.equalsIgnoreCase("quit")) {
                    System.out.println("[Peer] Host closed connection.");
                    break;
                }
                System.out.println("[Host] " + response);
            }
        } catch (IOException ex) {
            System.err.println("Peer error: " + ex.getMessage());
        }
    }
}
