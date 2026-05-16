import java.util.ArrayList;

public class FindAvailableDeeper {

   static ArrayList<String> availableCoordinate = new ArrayList<>();
   
   public static void findAvailableDeeper(int r, int c){
      int currentState = GameBoard.stoneBtn[r][c].getState();

      if (FindAvailableDirection.availableDirection[0] == 1){
         int r0 = r; int c0 = c;
         while (true){
            r0 --; c0 --;
            // 판의 끝에 도달하거나
            if (r0 < 0 || c0 < 0) break;
            // 빈칸을 만나거나
            else if (GameBoard.stoneBtn[r0][c0].getState() == 0){
               availableCoordinate.add(r0 + "," + c0);
               break;
            }
            // 자기 자신과 같은 종류의 돌을 만나면 종료
            else if (GameBoard.stoneBtn[r0][c0].getState() == currentState) break;
         }
      }

      if (FindAvailableDirection.availableDirection[1] == 1){
         int r1 = r; int c1 = c;
         while (true){
            r1 --;
            if (r1 < 0) break;
            else if (GameBoard.stoneBtn[r1][c1].getState() == 0){
               availableCoordinate.add(r1 + "," + c1);
               break;
            }
            else if (currentState == GameBoard.stoneBtn[r1][c1].getState()) break;
         }
      }

      if (FindAvailableDirection.availableDirection[2] == 1){
         int r2 = r; int c2 = c;
         while (true){
            r2 --; c2 ++;
            if (r2 < 0 || c2 >= 8) break;
            else if (GameBoard.stoneBtn[r2][c2].getState() == 0){
               availableCoordinate.add(r2 + "," + c2);
               break;
            } 
            else if (currentState == GameBoard.stoneBtn[r2][c2].getState()) break;
         }
      }

      if (FindAvailableDirection.availableDirection[3] == 1){
         int r3 = r; int c3 = c;
         while (true){
            c3 --;
            if (c3 < 0) break;
            else if (GameBoard.stoneBtn[r3][c3].getState() == 0){
               availableCoordinate.add(r3 + "," + c3);
               break;
            } 
            else if (currentState == GameBoard.stoneBtn[r3][c3].getState()) break;
         }
      }

      if (FindAvailableDirection.availableDirection[4] == 1){
         int r4 = r; int c4 = c;
         while (true){
            c4 ++;
            if (c4 >= 8) break;
            else if (GameBoard.stoneBtn[r4][c4].getState() == 0){
               availableCoordinate.add(r4 + "," + c4);
               break;
            } 
            else if (currentState == GameBoard.stoneBtn[r4][c4].getState()) break;
         }
      }

      if (FindAvailableDirection.availableDirection[5] == 1){
         int r5 = r; int c5 = c;
         while (true){
            r5 ++; c5 --;
            if (r5 >= 8 || c5 < 0) break;
            else if (GameBoard.stoneBtn[r5][c5].getState() == 0){
               availableCoordinate.add(r5 + "," + c5);
               break;
            } 
            else if (currentState == GameBoard.stoneBtn[r5][c5].getState()) break;
         }
      }

      if (FindAvailableDirection.availableDirection[6] == 1){
         int r6 = r; int c6 = c;
         while (true){
            r6 ++;
            if (r6 >= 8) break;
            else if (GameBoard.stoneBtn[r6][c6].getState() == 0){
               availableCoordinate.add(r6 + "," + c6);
               break;
            } 
            else if (currentState == GameBoard.stoneBtn[r6][c6].getState()) break;
         }
      }

      if (FindAvailableDirection.availableDirection[7] == 1){
         int r7 = r; int c7 = c;
         while (true){
            r7 ++; c7 ++;
            if (r7 >= 8 || c7 >= 8) break;
            else if (GameBoard.stoneBtn[r7][c7].getState() == 0){
               availableCoordinate.add(r7 + "," + c7);
               break;
            } 
            else if (currentState == GameBoard.stoneBtn[r7][c7].getState()) break;
         }
      }
   }
}
