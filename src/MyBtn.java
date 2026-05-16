// 버튼을 위한 클래스
import javax.swing.JButton;

public class MyBtn extends JButton {
   int state;

   MyBtn(){
      state = 0;
   }

   public int getState(){
      return state;
   }

   public void setState(int state){
      this.state = state;
   }
}
