package chathost;

import java.io.*;
import java.net.*;
import java.util.Date;

public class WebPageGrabber {

    public static void main(String[] args) {
        String target = "https://www.saurabbudhathoki.com.np";
        try {
            URL site = new URL(target);
            URLConnection conn = site.openConnection();
            conn.setConnectTimeout(5000);
            conn.setReadTimeout(5000);

            // Print response headers/metadata first
            System.out.println("URL           : " + target);
            System.out.println("Content-Type  : " + conn.getContentType());
            System.out.println("Content-Length: " + conn.getContentLength());
            System.out.println("Last-Modified : " + new Date(conn.getLastModified()));
            System.out.println("\n--- Page Content ---");

            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()))) {
                String row;
                while ((row = br.readLine()) != null) {
                    System.out.println(row);
                }
            }
        } catch (IOException ex) {
            System.err.println("Fetch error: " + ex.getMessage());
        }
    }
}
