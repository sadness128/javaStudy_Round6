// 돌을 뒤집을 수 있는 방향을 찾아주는 클래스

public class FindFlipDirection {
   static int[] flipDirection = new int[8];

   // 돌을 놓은 위치 [r,c]
   public static void findFlipDirection(boolean blackPlayer, int r, int c){
      if (blackPlayer){
         if (r-1 >= 0 && c-1 >= 0 && GameBoard.stoneBtn[r-1][c-1].getState() == 2) flipDirection[0] = 1;
         if (r-1 >= 0 && GameBoard.stoneBtn[r-1][c].getState() == 2) flipDirection[1] = 1;
         if (r-1 >= 0 && c+1 < 8 && GameBoard.stoneBtn[r-1][c+1].getState() == 2) flipDirection[2] = 1;
         if (c-1 >= 0 && GameBoard.stoneBtn[r][c-1].getState() == 2) flipDirection[3] = 1;
         if (c+1 < 8 && GameBoard.stoneBtn[r][c+1].getState() == 2) flipDirection[4] = 1;
         if (r+1 < 8 && c-1 >= 0 && GameBoard.stoneBtn[r+1][c-1].getState() == 2) flipDirection[5] = 1;
         if (r+1 < 8 && GameBoard.stoneBtn[r+1][c].getState() == 2) flipDirection[6] = 1;
         if (r+1 < 8 && c+1 < 8 && GameBoard.stoneBtn[r+1][c+1].getState() == 2) flipDirection[7] = 1;

         FindFlipDeeper.findFlipDeeper(blackPlayer, r, c);
         for (int i = 0; i < 8; i ++) flipDirection[i] = 0;
      }

      else{
         if (r-1 >= 0 && c-1 >= 0 && GameBoard.stoneBtn[r-1][c-1].getState() == 1) flipDirection[0] = 1;
         if (r-1 >= 0 && GameBoard.stoneBtn[r-1][c].getState() == 1) flipDirection[1] = 1;
         if (r-1 >= 0 && c+1 < 8 && GameBoard.stoneBtn[r-1][c+1].getState() == 1) flipDirection[2] = 1;
         if (c-1 >= 0 && GameBoard.stoneBtn[r][c-1].getState() == 1) flipDirection[3] = 1;
         if (c+1 < 8 && GameBoard.stoneBtn[r][c+1].getState() == 1) flipDirection[4] = 1;
         if (r+1 < 8 && c-1 >= 0 && GameBoard.stoneBtn[r+1][c-1].getState() == 1) flipDirection[5] = 1;
         if (r+1 < 8 && GameBoard.stoneBtn[r+1][c].getState() == 1) flipDirection[6] = 1;
         if (r+1 < 8 && c+1 < 8 && GameBoard.stoneBtn[r+1][c+1].getState() == 1) flipDirection[7] = 1;
      
         FindFlipDeeper.findFlipDeeper(blackPlayer, r, c);
         for (int i = 0; i < 8; i ++) flipDirection[i] = 0;
      }
   }
}
