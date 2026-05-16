import java.io.*;
import java.net.Socket;

public class Sender extends Thread{
   Socket socket;
   static DataOutputStream out;

   Sender (Socket socket){
      this.socket = socket;
      try{
         out = new DataOutputStream(socket.getOutputStream());
      } catch (Exception e) {e.getStackTrace();}
   }

   public static void sendInfo (String s){
      try{
         out.writeUTF(s);
      } catch (IOException e) {e.getStackTrace();}
   }
   
   public static String setInfo(Boolean blackPlayer, int r, int c){
      String sendString = "Info!";
      if (blackPlayer) sendString = "1 ";
      else sendString = "2 ";

      sendString += r + " ";
      sendString += c;

      return sendString;
   }
}
