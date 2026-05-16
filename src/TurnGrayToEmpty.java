import java.awt.Color;

public class TurnGrayToEmpty {
   public static void turnGrayToEmpty(){
      for (int r = 0; r < 8; r ++){
         for (int c = 0; c < 8; c ++){
            if (GameBoard.stoneBtn[r][c].getState() == 3){
               GameBoard.stoneBtn[r][c].setIcon(null);
               GameBoard.stoneBtn[r][c].setBackground(new Color(20, 153, 112));
               GameBoard.stoneBtn[r][c].setState(0);
            }
         }
      }
   }
}
