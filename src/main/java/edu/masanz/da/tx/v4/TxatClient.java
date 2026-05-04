package edu.masanz.da.tx.v4;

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

            requestName(out, in, userInput);

            new Thread(() -> {
                while (in.hasNextLine()) {
                    System.out.println("\n" + in.nextLine());
                }
            }).start();

            System.out.println("Ya puedes escribir mensajes:");
            while (userInput.hasNextLine()) {
                String message = userInput.nextLine();
                out.println(message);
                if (message.equals("BYE")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("No se pudo conectar al servidor. Esta encendido?");
        }
        System.out.println("FIN.");
    }

    private String requestName(PrintWriter out, Scanner in, Scanner userInput) {
        while (true) {
            System.out.println("Conectado al servidor. Escribe tu nombre:");
            String name = userInput.nextLine().trim();
            out.println(name);

            if (in.hasNextLine() && in.nextLine().equals("OK")) {
                return name;
            }

            System.out.println("Ese nombre no está disponible. Elige otro.");
        }
    }

}
