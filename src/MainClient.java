public class MainClient {
    public static void main(String[] args) {
        Client client= new Client("Federico");
        client.connetti("localHost",5000);
        System.out.println(Stile.BIANCO + Stile.SfondoV + "Client connesso al server" + Stile.RESET);
        client.scrivi();
        client.leggi();

    }
}