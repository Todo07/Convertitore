import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public  class Client {

    public static void startClient(String host, int port) {

        try (Socket socket = new Socket(host, port)) {

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            System.out.print("LOGIN o REGISTER: ");
            String scelta = sc.nextLine();

            System.out.print("Username: ");
            String user = sc.nextLine();

            System.out.print("Password: ");
            String pass = sc.nextLine();

            out.println(scelta);
            out.println(user);
            out.println(pass);

            String risposta = in.readLine();
            if (risposta.equals("LOGIN_FAILED")) {
                System.out.println("Login fallito");
                return;
            }

            System.out.println(risposta);

            // CONVERSIONE
            System.out.print("Valuta iniziale (EUR): ");
            String from = sc.nextLine();

            System.out.print("Valuta finale (USD): ");
            String to = sc.nextLine();

            System.out.print("Importo: ");
            String imp = sc.nextLine();

            out.println(from);
            out.println(to);
            out.println(imp);

            System.out.println(in.readLine());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
