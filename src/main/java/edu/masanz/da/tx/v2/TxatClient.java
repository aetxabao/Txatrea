package edu.masanz.da.tx.v2;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class TxatClient {

    private static final int PORT = 12345;
    private static final String HOST = "localhost";

    public static void main(String[] args) {
        new TxatClient().start();
    }

    public void start() {
        try (Socket socket = new Socket(HOST, PORT);
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner in = new Scanner(socket.getInputStream());
             Scanner userInput = new Scanner(System.in)) {

            System.out.println("Conectado al servidor. Escribe tu nombre:");
            String name = userInput.nextLine();

            new Thread(() -> {
                while (in.hasNextLine()) {
                    System.out.println("\n" + in.nextLine());
                }
            }).start();

            System.out.println("Ya puedes escribir mensajes:");
            while (userInput.hasNextLine()) {
                out.println(name + ": " + userInput.nextLine());
            }

        } catch (IOException e) {
            System.out.println("No se pudo conectar al servidor. Esta encendido?");
        }
    }

}
