import java.awt.Color;

public class Score {
   public static void setScore(){
      int blackScore = 0;
      int whiteScore = 0;
      for (int r = 0; r < 8; r ++){
         for (int c = 0; c < 8; c ++){
            if (GameBoard.stoneBtn[r][c].getState() == 1)
               blackScore ++;
            else if (GameBoard.stoneBtn[r][c].getState() == 2)
               whiteScore ++;
         }
      }

      GameBoard.blackScoreLabel.setText("Black#: " + blackScore);
      GameBoard.whiteScoreLabel.setText("White#: " + whiteScore);
      GameBoard.whiteScoreLabel.setForeground(Color.WHITE);
   }
}
