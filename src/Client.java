import java.net.*;
import java.io.*;

public class Client {
   static Sender sender;
   static GameBoard gameBoard2;
   static Receiver receiver2;
   Client(){
      gameBoard2 = new GameBoard();
      String serverIp = "localhost";
      try{
         Socket socket = new Socket (serverIp, 16110);
         System.out.println("서버에 연결됐어용~");

         sender = new Sender(socket);
         receiver2 = new Receiver(socket);

         sender.start();
         receiver2.start();
      } catch (UnknownHostException ce) {
         ce.printStackTrace();
      } catch (IOException ie) {
         ie.printStackTrace();
      } catch (Exception e) {
         e.printStackTrace();
      }
   }
}
