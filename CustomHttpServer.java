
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
    public void handleClient(Socket clientSocket){
        try {
            InputStream input = clientSocket.getInputStream();
            BufferedReader reader = new BufferedReader(new InputStreamReader(input));
            String line = reader.readLine();
            String[] parts = line.split(" ");
            String path = parts[1];
            OutputStream output = clientSocket.getOutputStream();
            PrintWriter writer = new PrintWriter(output,true);
            while(line != null && !line.isEmpty()){
                System.out.println(line);
                line = reader.readLine();
            }
            switch(path){
                case "/" -> {
                    String html = "<h1>Hello world from bedrock!!!</h1>";
                    String message = "HTTP/1.1 200 OK\r\n";
                    writeStatusLine(writer,message);
                    writeHeaders(writer,html);
                    writeDelimeter(writer);
                    writeBody(writer,html);

                }
                case "/favicon.ico" -> {
                    String message = "HTTP/1.1 204 No Content\r\n";
                    writeStatusLine(writer,message);
                }
                
                default -> {
                    String message = "HTTP/1.1 404 Not Found\r\n";
                    String html = "<h1>404 Error: This path does not exist on Burhan's Engine!</h1>";
                    writeStatusLine(writer,message);
                    writeHeaders(writer,html);
                    writeDelimeter(writer);
                    writeBody(writer,html);
                }
            }

            writer.flush();


            clientSocket.close();
            System.out.println("--------------------------------------\n");
        } catch (IOException e) {
            System.out.println("Stream read failure : " + e.getMessage());
        }
    }
    public void writeStatusLine(PrintWriter writer,String message){
        writer.print(message);
    }
    public void writeHeaders(PrintWriter writer,String html){
        byte[] htmlBytes = html.getBytes(StandardCharsets.UTF_8);
        int length = htmlBytes.length;
        writer.print("Content-Type: text/html\r\n");
        writer.print("Content-Length: "+length+"\r\n");
    }
    public void writeDelimeter(PrintWriter writer){
        writer.print("\r\n");
    }
    public void writeBody(PrintWriter writer,String html){
        writer.print(html);
    }
}