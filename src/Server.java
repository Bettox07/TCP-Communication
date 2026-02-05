import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private int porta;

    public Server(int porta) throws IOException {
        this.porta = porta;

        serverSocket = new ServerSocket(porta);
    }

    public Socket attendi() {
        socket = serverSocket.accept();
    }

    public void scrivi(){

    }

    public void leggi(){

    }

    public void chiudi(){

    }
}
