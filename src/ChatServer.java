import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Scanner;

public class ChatServer {

    ArrayList<Client> clients = new ArrayList<>();

    public void sendAll(String message){
        for(Client client : clients){
            client.sendMessage(message);
        }
    }

    public void run(){

        try {
            // создаем серверный сокет на порту 1234
            ServerSocket server = new ServerSocket(1234);
            while(true) {
                System.out.println("Waiting...");
                // ждем клиента из сети
                Socket socket = server.accept();
                System.out.println("Client connected!");

                // создаем клиента на своей стороне
                Client client = new Client(socket, this);
                clients.add(client);

                // запускаем поток
                Thread thread = new Thread(client);
                thread.start();
            }
        } catch (IOException e){
            e.printStackTrace();
        }

    }

    public static void main(String[] args){
        new ChatServer().run();
    }
}