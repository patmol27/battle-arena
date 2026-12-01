package game;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.nio.file.StandardOpenOption;

public class battleArenaServer {

    public static void main(String[] args) {




             Path file = Path.of("GameResult.txt");


             try(ServerSocket serverSocket = new ServerSocket(5000)) {
                 System.out.println("Server is up, waiting for client...");


                 while (true){
                     try(Socket clientSocket = serverSocket.accept();
                         BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()))) {
                         System.out.println("Client connected");

                         String winner = in.readLine();
                         System.out.println("Result sent \n " + winner);

                         Files.writeString(file,winner + System.lineSeparator(),
                                 StandardOpenOption.CREATE,
                                 StandardOpenOption.APPEND);






                     }catch (IOException e){
                         e.getMessage();
                     }
                     System.out.println("Result saved");

                 }




             }catch (IOException e){
                 e.getMessage();
             }




    }
}
