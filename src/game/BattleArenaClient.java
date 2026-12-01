package game;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class BattleArenaClient {



    public static void sendResult(String winner) {

        try(Socket socket = new Socket("localhost",5000)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);


            out.println(winner);

            System.out.println("result sent");


        }catch (IOException e){
            System.out.println(e.getMessage());
        }

    }
}
