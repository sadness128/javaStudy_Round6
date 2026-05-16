// 돌을 놓을 수 있는 위치를 보여주는 클래스
// FindDeeper에서 찾은 위치의 버튼에 회색돌 이미지 아이콘을 넣는다.
// 버튼의 상태를 3번으로 설정한다.
// 상태가 1번인 버튼을 보이지 않게 설정한다? >> 보류

import java.awt.Color;

public class ShowAvailable {
   static int availableCount = 0;
   public static void showAvailable(){
      availableCount = FindAvailableDeeper.availableCoordinate.size();
      
      for (int i = 0; i < FindAvailableDeeper.availableCoordinate.size(); i ++){
         //System.out.print(FindAvailableDeeper.availableCoordinate.get(i) + " ");
         String[] xy = FindAvailableDeeper.availableCoordinate.get(i).split(",");
         int x = Integer.parseInt(xy[0]);
         int y = Integer.parseInt(xy[1]);
         GameBoard.stoneBtn[x][y].setIcon(GameBoard.grayStone);
         GameBoard.stoneBtn[x][y].setState(3);
      }

      FindAvailableDeeper.availableCoordinate.clear();
      //if (FindAvailableDeeper.availableCoordinate.isEmpty())
         //System.out.println("Coordinate Empty~");
   }
}
