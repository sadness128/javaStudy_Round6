import java.net.*;
import java.io.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Server {
   static Sender sender;
   static Receiver receiver;
   static GameBoard gameBoard;
   public static void main(String[] args){
      ServerSocket serverSocket = null;
      Socket socket = null;
      gameBoard = new GameBoard();

      try {
         serverSocket = new ServerSocket(16110);
         System.out.println(getTime() + "서버가 준비됐어용~");

         socket = serverSocket.accept();

         sender = new Sender(socket);
         receiver = new Receiver(socket);

         sender.start();
         receiver.start();
      } catch (IOException e) {
         e.printStackTrace();
      }
   }

   static String getTime() {
      SimpleDateFormat f = new SimpleDateFormat("[hh:mm:ss]");
      return f.format(new Date());
   }
}
