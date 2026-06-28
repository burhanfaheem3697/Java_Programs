
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;


public class CustomHttpServer {
    public static void main(String[] args) {
        try(ServerSocket serverSocket = new ServerSocket(8000)){
            System.out.println("Server is listening on port : 8000");
            HttpServer httpServer = new HttpServer();
            while (true) { 
                Socket clienSocket = serverSocket.accept();
                httpServer.handleClient(clienSocket);
                

            }
        } catch(IOException e){
            System.out.println("System failure binding port : " + e.getMessage());
        }
    }
}


class HttpServer{
    private String html = "<h1>Hello from the bedrock!!!</h1>";
    public void handleClient(Socket clientSocket){
        try {
            InputStream input = clientSocket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            String line;
            while((line = reader.readLine()) != null && !line.isEmpty()){
                System.out.println(line);
            }

            OutputStream output = clientSocket.getOutputStream();
            PrintWriter writer = new PrintWriter(output,true);
            writeStatusLine(writer);
            writeHeaders(writer);
            writeDelimeter(writer);
            writeBody(writer);

            writer.flush();


            clientSocket.close();
            System.out.println("--------------------------------------\n");
        } catch (IOException e) {
            System.out.println("Stream read failure : " + e.getMessage());
        }
    }
    public void writeStatusLine(PrintWriter writer){
        writer.print("HTTP/1.1 200 OK\r\n");
    }
    public void writeHeaders(PrintWriter writer){
        byte[] htmlBytes = html.getBytes(StandardCharsets.UTF_8);
        int length = htmlBytes.length;
        writer.print("Content-Type: text/html\r\n");
        writer.print("Content-Length: "+length+"\r\n");
    }
    public void writeDelimeter(PrintWriter writer){
        writer.print("\r\n");
    }
    public void writeBody(PrintWriter writer){
        writer.print(html);
    }
}