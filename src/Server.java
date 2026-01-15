import java.io.*;
import java.net.*;
import java.util.HashMap;
import java.util.Map;

public class Server {

    private static final String FILE_UTENTI = "users.txt";

    private static Map<String, Double> cambi = new HashMap<>();

    public static void startServer(int port) {

        // tassi di cambio fissi
        cambi.put("EURUSD", 1.10);
        cambi.put("USDEUR", 0.91);

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server avviato...");

            while (true) {
                Socket socket = serverSocket.accept();
                gestisciClient(socket);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void gestisciClient(Socket socket) {
        try {
            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            // LOGIN O REGISTRAZIONE
            String scelta = in.readLine(); // LOGIN o REGISTER
            String user = in.readLine();
            String pass = in.readLine();

            if (scelta.equals("REGISTER")) {
                salvaUtente(user, pass);
                out.println("REGISTER_OK");
            }

            if (scelta.equals("LOGIN")) {
                if (!controllaLogin(user, pass)) {
                    out.println("LOGIN_FAILED");
                    socket.close();
                    return;
                }
                out.println("LOGIN_OK");
            }

            // CONVERSIONE
            String from = in.readLine();
            String to = in.readLine();
            double importo = Double.parseDouble(in.readLine());

            String chiave = from + to;
            double risultato = importo * cambi.get(chiave);

            out.println("Risultato: " + risultato);

            socket.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static boolean controllaLogin(String user, String pass) throws Exception {
        File file = new File(FILE_UTENTI);
        if (!file.exists()) return false;

        BufferedReader br = new BufferedReader(new FileReader(file));
        String riga;

        while ((riga = br.readLine()) != null) {
            String[] dati = riga.split(";");
            if (dati[0].equals(user) && dati[1].equals(pass)) {
                br.close();
                return true;
            }
        }
        br.close();
        return false;
    }

    private static void salvaUtente(String user, String pass) throws Exception {
        BufferedWriter bw = new BufferedWriter(
                new FileWriter(FILE_UTENTI, true));
        bw.write(user + ";" + pass);
        bw.newLine();
        bw.close();
    }
}
