public class Main {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Usa: java Main server | client");
            return;
        }

        if (args[0].equalsIgnoreCase("server")) {
            Server.startServer(5000);
        } else {
            Client.startClient("localhost", 5000);
        }
    }
}
