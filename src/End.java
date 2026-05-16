public class End {

   static int endCase;
   
   public static boolean isEnd(){
      boolean result;
      
      // 판에 자리가 없는 경우
      for (int r = 0; r < 8; r ++){
         for (int c = 0; c < 8; c ++){
            if (GameBoard.stoneBtn[r][c].getState() == 0){
               result = false;
               return result; 
            }
            else if (GameBoard.stoneBtn[r][c].getState() == 3){
               result = false;
               return result;
            }
         }
      }
      result = true;
      endCase = 1;

      // 판에 한 종류의 돌만 있는 경우
      int blackScore, whiteScore;
      String[] bs = GameBoard.blackScoreLabel.getText().split(" ");
      blackScore = Integer.parseInt(bs[1]);
      //System.out.println("Black Score: " + blackScore);
      String[] ws = GameBoard.whiteScoreLabel.getText().split(" ");
      whiteScore = Integer.parseInt(ws[1]);
      //System.out.println("White Score: " + whiteScore);

      if (blackScore == 0 && whiteScore != 0 || blackScore != 0 && whiteScore == 0)
         result = true;
      endCase = 2;

      // 둘 다 놓을 수 있는 경우가 없는 경우
      boolean isBlackPlayer = true;
      int blackAvailableNum;
      FindAvailableDirection.findAvailableDirection(isBlackPlayer);
      blackAvailableNum = FindAvailableDeeper.availableCoordinate.size();
      FindAvailableDeeper.availableCoordinate.clear();

      isBlackPlayer = false; // 백돌에 대해..
      int whiteAvailableNum;
      FindAvailableDirection.findAvailableDirection(isBlackPlayer);
      whiteAvailableNum = FindAvailableDeeper.availableCoordinate.size();
      FindAvailableDeeper.availableCoordinate.clear();

      if (blackAvailableNum == 0 && whiteAvailableNum == 0)
         result = true;
      endCase = 3;

      return result;
   }
}
