
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class TcpServer {
    public static void main(String[] args) throws Exception{
        try(ServerSocket serverSocket = new ServerSocket(8000)){
            System.out.println("The server is listening on port : 8000");

            while(true){
                Socket clientSocket = serverSocket.accept();
                handleClient(clientSocket);
            }
        } catch (IOException e) {
            System.out.println("system failure binding port : " + e.getMessage());
        }
    }

    private static void handleClient(Socket clientSocket){
        try {
            InputStream input = clientSocket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            String line;
            while((line = reader.readLine()) != null && !line.isEmpty()){
                System.out.println(line);
            }

            clientSocket.close();
            System.out.println("-----------------------------------\n");
            
        } catch (IOException e) {
            System.out.println("Stream read failure : " + e.getMessage());
        }

    }
}