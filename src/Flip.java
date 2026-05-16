public class Flip {
   public static void flip(boolean blackPlayer){
      for (int i = 0; i < FindFlipDeeper.flipCoordinate.size(); i ++){
         //System.out.println(FindFlipDeeper.flipCoordinate.get(i) + " ");
         String[] xy = FindFlipDeeper.flipCoordinate.get(i).split(",");
         int x = Integer.parseInt(xy[0]);
         int y = Integer.parseInt(xy[1]);

         if (blackPlayer){
            GameBoard.stoneBtn[x][y].setIcon(GameBoard.blackStone);
            GameBoard.stoneBtn[x][y].setState(1);
         }
         else{
            GameBoard.stoneBtn[x][y].setIcon(GameBoard.whiteStone);
            GameBoard.stoneBtn[x][y].setState(2);
         }
      }

      FindFlipDeeper.flipCoordinate.clear();
   }
}
