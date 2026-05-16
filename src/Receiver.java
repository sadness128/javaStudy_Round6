import java.awt.Color;
import java.io.*;
import java.net.*;

public class Receiver extends Thread{
   Socket socket;
   DataInputStream in;

   Receiver(Socket socket){
      this.socket = socket;
      try{
         in = new DataInputStream(socket.getInputStream());
      } catch (IOException e) {e.printStackTrace();}
   }

   public void run(){
      while (in != null){
         try {
            // for (int i = 0; i < 8; i ++){
            //    for (int j = 0; j < 8; j ++){
            //       Server.gameBoard.stoneBtn[i][j].setEnabled(true);
            //    }
            // }

            String input = in.readUTF();
            if (input.isEmpty()) continue;
            System.out.println(input);
            String[] receiveString = input.split(" ");

            int turnInfo = Integer.parseInt(receiveString[0]);
            int r = Integer.parseInt(receiveString[1]);
            int c = Integer.parseInt(receiveString[2]);

            System.out.println("Turn: " + turnInfo);
            System.out.println("Row: " + r);
            System.out.println("Col: " + c);

            if (turnInfo == 1){ // blackPlayer 차례 -> 직전에 whitePlayer 차례였음!
               Server.gameBoard.blackPlayer = false;
               if (r >= 0 && r < 8 && c >= 0 && c < 8){
                  Server.gameBoard.stoneBtn[r][c].setIcon(Server.gameBoard.whiteStone);
                  Server.gameBoard.stoneBtn[r][c].setState(2);
                  TurnGrayToEmpty.turnGrayToEmpty();
                  FindFlipDirection.findFlipDirection(Server.gameBoard.blackPlayer, r, c);
                  Score.setScore();
               }
               else{
                  FindAvailableDirection.findAvailableDirection(Server.gameBoard.blackPlayer);
                  ShowAvailable.showAvailable();
               }
               Server.gameBoard.blackPlayer = true;
               Server.gameBoard.turnLabel2.setText("BLACK");
               Server.gameBoard.turnLabel2.setForeground(Color.BLACK);
               
               FindAvailableDirection.findAvailableDirection(Server.gameBoard.blackPlayer);
               if (FindAvailableDeeper.availableCoordinate.isEmpty()){
                  Server.gameBoard.blackPlayer = false;
                  String sendString = Server.sender.setInfo(Server.gameBoard.blackPlayer, 10, 10);
                  Server.sender.sendInfo(sendString);
                  
                  // for (int i = 0; i < 8; i ++){
                  //    for (int j = 0; j < 8; j ++){
                  //        Server.gameBoard.stoneBtn[i][j].setEnabled(false);
                  //        Client.gameBoard2.stoneBtn[i][j].setEnabled(false);
                  //    }
                  // }
                 TurnGrayToEmpty.turnGrayToEmpty();
               }
               // 내가 할 게 없으면?
               ShowAvailable.showAvailable();
            }

            else if (turnInfo == 2){ // whitePlayer 차례 -> 직전에 blackPlyer 차례였음!
               Server.gameBoard.blackPlayer = true;
               if (r >= 0 && r < 8 && c >= 0 && c < 8){
                  Server.gameBoard.stoneBtn[r][c].setIcon(Server.gameBoard.blackStone);
                  Server.gameBoard.stoneBtn[r][c].setState(1);
                  TurnGrayToEmpty.turnGrayToEmpty();
                  FindFlipDirection.findFlipDirection(Server.gameBoard.blackPlayer, r, c);
                  Score.setScore();
               }
               else{
                  FindAvailableDirection.findAvailableDirection(Server.gameBoard.blackPlayer);
                  ShowAvailable.showAvailable();
               }
               Server.gameBoard.blackPlayer = false;
               Server.gameBoard.turnLabel2.setText("WHITE");
               Server.gameBoard.turnLabel2.setForeground(Color.WHITE);
               
               FindAvailableDirection.findAvailableDirection(Server.gameBoard.blackPlayer);
               if (FindAvailableDeeper.availableCoordinate.isEmpty()){
                  Server.gameBoard.blackPlayer = false;
                  String sendString = Server.sender.setInfo(Server.gameBoard.blackPlayer, 10, 10);
                  Server.sender.sendInfo(sendString);
                  
                  // for (int i = 0; i < 8; i ++){
                  //    for (int j = 0; j < 8; j ++){
                  //        Server.gameBoard.stoneBtn[i][j].setEnabled(false);
                  //        Client.gameBoard2.stoneBtn[i][j].setEnabled(false);
                  //    }
                  // }
                  TurnGrayToEmpty.turnGrayToEmpty();
               }
               // 내가 할 게 없으면?
               ShowAvailable.showAvailable();
            }

         } catch (IOException e) {e.printStackTrace();}
      }
   }
}
