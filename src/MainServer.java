import java.io.IOException;

public class MainServer {
    public static void main(String[] args) {
        int porta = 12345;

        try {
            Server server = new Server(porta);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}