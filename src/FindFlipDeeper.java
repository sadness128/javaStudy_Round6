// 돌을 뒤집을 수 있는 위치를 찾고 뒤집어주는 클래스
import java.util.ArrayList;

public class FindFlipDeeper {

   static ArrayList<String> flipCoordinate = new ArrayList<>();
   static ArrayList<String> fc0 = new ArrayList<>();
   static ArrayList<String> fc1 = new ArrayList<>();
   static ArrayList<String> fc2 = new ArrayList<>();
   static ArrayList<String> fc3 = new ArrayList<>();
   static ArrayList<String> fc4 = new ArrayList<>();
   static ArrayList<String> fc5 = new ArrayList<>();
   static ArrayList<String> fc6 = new ArrayList<>();
   static ArrayList<String> fc7 = new ArrayList<>();
   
   public static void findFlipDeeper(boolean blackPlayer, int r, int c){
      if (blackPlayer){
         if (FindFlipDirection.flipDirection[0] == 1){
            int r0 = r; int c0 = c;
            while (true){
               r0 --; c0 --;
               if (r0 < 0 || c0 < 0 || GameBoard.stoneBtn[r0][c0].getState() == 0){
                  fc0.clear();
                  break;
               } 
               else if (GameBoard.stoneBtn[r0][c0].getState() == 1) break;
               fc0.add(r0 + "," + c0);
            }
         }

         if (FindFlipDirection.flipDirection[1] == 1){
            int r1 = r; int c1 = c;
            while (true){
               r1 --;
               if (r1 < 0 || GameBoard.stoneBtn[r1][c1].getState() == 0){
                  fc1.clear();
                  break;
               } 
               else if (GameBoard.stoneBtn[r1][c1].getState() == 1) break;
               fc1.add(r1 + "," + c1);
            }
         }

         if (FindFlipDirection.flipDirection[2] == 1){
            int r2 = r; int c2 = c;
            while (true){
               r2 --; c2 ++;
               if (r2 < 0 || c2 >= 8 || GameBoard.stoneBtn[r2][c2].getState() == 0){
                  fc2.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r2][c2].getState() == 1) break;
               fc2.add(r2 + "," + c2);
            }
         }

         if (FindFlipDirection.flipDirection[3] == 1){
            int r3 = r; int c3 = c;
            while (true){
               c3 --;
               if (c3 < 0 || GameBoard.stoneBtn[r3][c3].getState() == 0){
                  fc3.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r3][c3].getState() == 1) break;
               fc3.add(r3 + "," + c3);
            }
         }

         if (FindFlipDirection.flipDirection[4] == 1){
            int r4 = r; int c4 = c;
            while (true){
               c4 ++;
               if (c4 >= 8 || GameBoard.stoneBtn[r4][c4].getState() == 0){
                  fc4.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r4][c4].getState() == 1) break;
               fc4.add(r4 + "," + c4);
            }
         }

         if (FindFlipDirection.flipDirection[5] == 1){
            int r5 = r; int c5 = c;
            while (true){
               r5 ++; c5 --;
               if (r5 >= 8 || c5 < 0 || GameBoard.stoneBtn[r5][c5].getState() == 0){
                  fc5.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r5][c5].getState() == 1) break;
               fc5.add(r5 + "," + c5);
            }
         }

         if (FindFlipDirection.flipDirection[6] == 1){
            int r6 = r; int c6 = c;
            while (true){
               r6 ++;
               if (r6 >= 8 || GameBoard.stoneBtn[r6][c6].getState() == 0){
                  fc6.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r6][c6].getState() == 1) break;
               fc6.add(r6 + "," + c6);
            }
         }

         if (FindFlipDirection.flipDirection[7] == 1){
            int r7 = r; int c7 = c;
            while (true){
               r7 ++; c7 ++;
               if (r7 >= 8 || c7 >= 8 || GameBoard.stoneBtn[r7][c7].getState() == 0){
                  fc7.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r7][c7].getState() == 1) break;
               fc7.add(r7 + "," + c7);
            }
         }
      }
      
      else{
         if (FindFlipDirection.flipDirection[0] == 1){
            int r0 = r; int c0 = c;
            while (true){
               r0 --; c0 --;
               if (r0 < 0 || c0 < 0 || GameBoard.stoneBtn[r0][c0].getState() == 0){
                  fc0.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r0][c0].getState() == 2) break;
               fc0.add(r0 + "," + c0);
            }
         }

         if (FindFlipDirection.flipDirection[1] == 1){
            int r1 = r; int c1 = c;
            while (true){
               r1 --;
               if (r1 < 0 || GameBoard.stoneBtn[r1][c1].getState() == 0){
                  fc1.clear();
                  break;
               } 
               else if (GameBoard.stoneBtn[r1][c1].getState() == 2) break;
               fc1.add(r1 + "," + c1);
            }
         }

         if (FindFlipDirection.flipDirection[2] == 1){
            int r2 = r; int c2 = c;
            while (true){
               r2 --; c2 ++;
               if (r2 < 0 || c2 >= 8 || GameBoard.stoneBtn[r2][c2].getState() == 0){
                  fc2.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r2][c2].getState() == 2) break;
               fc2.add(r2 + "," + c2);
            }
         }

         if (FindFlipDirection.flipDirection[3] == 1){
            int r3 = r; int c3 = c;
            while (true){
               c3 --;
               if (c3 < 0 || GameBoard.stoneBtn[r3][c3].getState() == 0){
                  fc3.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r3][c3].getState() == 2) break;
               fc3.add(r3 + "," + c3);
            }
         }

         if (FindFlipDirection.flipDirection[4] == 1){
            int r4 = r; int c4 = c;
            while (true){
               c4 ++;
               if (c4 >= 8 || GameBoard.stoneBtn[r4][c4].getState() == 0){
                  fc4.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r4][c4].getState() == 2) break;
               fc4.add(r4 + "," + c4);
            }
         }

         if (FindFlipDirection.flipDirection[5] == 1){
            int r5 = r; int c5 = c;
            while (true){
               r5 ++; c5 --;
               if (r5 >= 8 || c5 < 0 || GameBoard.stoneBtn[r5][c5].getState() == 0){
                  fc5.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r5][c5].getState() == 2) break;
               fc5.add(r5 + "," + c5);
            }
         }

         if (FindFlipDirection.flipDirection[6] == 1){
            int r6 = r; int c6 = c;
            while (true){
               r6 ++;
               if (r6 >= 8 || GameBoard.stoneBtn[r6][c6].getState() == 0){
                  fc6.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r6][c6].getState() == 2) break;
               fc6.add(r6 + "," + c6);
            }
         }

         if (FindFlipDirection.flipDirection[7] == 1){
            int r7 = r; int c7 = c;
            while (true){
               r7 ++; c7 ++;
               if (r7 >= 8 || c7 >= 8 || GameBoard.stoneBtn[r7][c7].getState() == 0){
                  fc7.clear();
                  break;
               }
               else if (GameBoard.stoneBtn[r7][c7].getState() == 2) break;
               fc7.add(r7 + "," + c7);
            }
         }
      }

      for (String s : fc0) flipCoordinate.add(s);
      for (String s : fc1) flipCoordinate.add(s);
      for (String s : fc2) flipCoordinate.add(s);
      for (String s : fc3) flipCoordinate.add(s);
      for (String s : fc4) flipCoordinate.add(s);
      for (String s : fc5) flipCoordinate.add(s);
      for (String s : fc6) flipCoordinate.add(s);
      for (String s : fc7) flipCoordinate.add(s);

      fc0.clear();
      fc1.clear();
      fc2.clear();
      fc3.clear();
      fc4.clear();
      fc5.clear();
      fc6.clear();
      fc7.clear();
      
      Flip.flip(blackPlayer);
         
   }
}
