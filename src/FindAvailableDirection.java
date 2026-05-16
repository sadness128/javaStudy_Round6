// 돌을 놓을 수 있는 방향을 찾아주는 클래스
public class FindAvailableDirection {
   // 방향을 나타내는 배열
   // 1이면 그 방향으로 전진해봐야함
   static int[] availableDirection = new int[8];
   

   // 각각의 칸마다 돌을 놓을 수 있는 위치를 알려주는 함수
   public static void findAvailableDirection(boolean blackPlayer){
      if (blackPlayer){
         // 흑돌 차례일 때 흑돌에 대해 탐색
         for (int r = 0; r < 8; r ++){
            for (int c = 0; c < 8; c ++){
               if (GameBoard.stoneBtn[r][c].getState() == 1){
                  if (r-1 >= 0 && c-1 >= 0 && GameBoard.stoneBtn[r-1][c-1].getState() == 2) availableDirection[0] = 1;
                  if (r-1 >= 0 && GameBoard.stoneBtn[r-1][c].getState() == 2) availableDirection[1] = 1;
                  if (r-1 >= 0 && c+1 < 8 && GameBoard.stoneBtn[r-1][c+1].getState() == 2) availableDirection[2] = 1;
                  if (c-1 >= 0 && GameBoard.stoneBtn[r][c-1].getState() == 2) availableDirection[3] = 1;
                  if (c+1 < 8 && GameBoard.stoneBtn[r][c+1].getState() == 2) availableDirection[4] = 1;
                  if (r+1 < 8 && c-1 >= 0 && GameBoard.stoneBtn[r+1][c-1].getState() == 2) availableDirection[5] = 1;
                  if (r+1 < 8 && GameBoard.stoneBtn[r+1][c].getState() == 2) availableDirection[6] = 1;
                  if (r+1 < 8 && c+1 < 8 && GameBoard.stoneBtn[r+1][c+1].getState() == 2) availableDirection[7] = 1;

                  FindAvailableDeeper.findAvailableDeeper(r, c);
                  for (int i = 0; i < 8; i ++) availableDirection[i] = 0;
               }
            }
         }
      }

      else{
         // 백돌 차례일 때 백돌에 대해 탐색
         for (int r = 0; r < 8; r ++){
            for (int c = 0; c < 8; c ++){
               if (GameBoard.stoneBtn[r][c].getState() == 2){
                  if (r-1 >= 0 && c-1 >= 0 && GameBoard.stoneBtn[r-1][c-1].getState() == 1) availableDirection[0] = 1;
                  if (r-1 >= 0 && GameBoard.stoneBtn[r-1][c].getState() == 1) availableDirection[1] = 1;
                  if (r-1 >= 0 && c+1 < 8 && GameBoard.stoneBtn[r-1][c+1].getState() == 1) availableDirection[2] = 1;
                  if (c-1 >= 0 && GameBoard.stoneBtn[r][c-1].getState() == 1) availableDirection[3] = 1;
                  if (c+1 < 8 && GameBoard.stoneBtn[r][c+1].getState() == 1) availableDirection[4] = 1;
                  if (r+1 < 8 && c-1 >= 0 && GameBoard.stoneBtn[r+1][c-1].getState() == 1) availableDirection[5] = 1;
                  if (r+1 < 8 && GameBoard.stoneBtn[r+1][c].getState() == 1) availableDirection[6] = 1;
                  if (r+1 < 8 && c+1 < 8 && GameBoard.stoneBtn[r+1][c+1].getState() == 1) availableDirection[7] = 1;

                  FindAvailableDeeper.findAvailableDeeper(r, c);
                  for (int i = 0; i < 8; i ++) availableDirection[i] = 0;
               }
            }
         }
      }
   }
}
