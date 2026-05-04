package edu.masanz.da.tx.v2;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.util.HashSet;
import java.util.Set;

public class TxatServer {

    private static final int PORT = 12345;

    private final Set<PrintWriter> clientWriters = new HashSet<>();

    public static void main(String[] args) {
        new TxatServer().start();
    }

    public void start() {
        System.out.println("Servidor iniciado en el puerto " + PORT);
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                new TxatClientHandler(serverSocket.accept(), clientWriters).start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
