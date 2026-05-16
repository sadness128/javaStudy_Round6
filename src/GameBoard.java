import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class GameBoard {
    JFrame gameBoardFrame = new JFrame("오델로");
    JPanel gameBoardPanel = new JPanel() {
      Image background = new ImageIcon(getClass().getResource("Main.jpg")).getImage();

      @Override
      protected void paintComponent(Graphics g) {
          super.paintComponent(g);
          g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
      }
    };

    static MyBtn[][] stoneBtn = new MyBtn[8][8];
    static ImageIcon blackStone = new ImageIcon("BlackStone.jpg");
    static ImageIcon whiteStone = new ImageIcon("WhiteStone.jpg");
    static ImageIcon grayStone = new ImageIcon("GrayStone.jpg");
  
    static Boolean blackPlayer = true;
    // true; 흑돌 유저
    // false; 백돌 유저

    JPanel sidePanel = new JPanel();
    JPanel scorePanel = new JPanel();
    JLabel turnLabel = new JLabel("TURN");
    static JLabel turnLabel2 = new JLabel("BLACK");
    static JLabel blackScoreLabel = new JLabel("Black#: ");
    static JLabel whiteScoreLabel = new JLabel("White#: ");

    JFrame resultFrame = new JFrame("종료");
    JPanel resultPanel = new JPanel();
    JLabel endLabel = new JLabel("GAME OVER!");
    JLabel winnerLabel = new JLabel();

    GameBoard(){
        // 프레임 기본 설정
        gameBoardFrame.setSize(665,487);
        gameBoardFrame.setResizable(false);
        gameBoardFrame.setLocationRelativeTo(null);
        gameBoardFrame.setLayout(null);
        gameBoardFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameBoardFrame.setVisible(true);

        // 게임판 패널 기본 설정
        gameBoardPanel.setLayout(null);
        gameBoardPanel.setBounds(0, 0, 450, 450);
        gameBoardFrame.add(gameBoardPanel);

        // 게임판 패널에 버튼 집어넣기
        int x = 25, y = 25;
        for (int r = 0; r < 8; r ++){
            for (int c = 0; c < 8; c ++){
                stoneBtn[r][c] = new MyBtn();
                stoneBtn[r][c].setBounds(x,y,50,50);
                x += 50;

                // 투명 버튼 설정
                /*
                stoneBtn[r][c].setBorderPainted(true);
                stoneBtn[r][c].setContentAreaFilled(false);
                stoneBtn[r][c].setFocusPainted(false);
                */
                stoneBtn[r][c].setBackground(new Color(20, 153, 112));
                stoneBtn[r][c].setBorder(new LineBorder(Color.BLACK, 2));

                stoneBtn[r][c].addActionListener(action4Btn);
                
                gameBoardFrame.add(stoneBtn[r][c]);
            }
            x = 25;
            y += 50;
        }
        stoneBtn[3][3].setIcon(whiteStone); stoneBtn[3][3].setState(2);  
        stoneBtn[3][4].setIcon(blackStone); stoneBtn[3][4].setState(1);
        stoneBtn[4][3].setIcon(blackStone); stoneBtn[4][3].setState(1);
        stoneBtn[4][4].setIcon(whiteStone); stoneBtn[4][4].setState(2);
        
        FindAvailableDirection.findAvailableDirection(blackPlayer);
        ShowAvailable.showAvailable();

        
        //sidePanel.setBackground(Color.GRAY);
        scorePanel.setBounds(450, 150, 201, 125);
        scorePanel.setBackground(Color.LIGHT_GRAY);
        scorePanel.setLayout(new FlowLayout(FlowLayout.CENTER, 1000, 0));
        turnLabel.setFont(new Font("Arial", Font.BOLD, 35));
        turnLabel2.setFont(new Font("Arial", Font.BOLD, 35));
        blackScoreLabel.setFont(new Font("Arial", Font.BOLD,17));
        whiteScoreLabel.setFont(new Font("Arial", Font.BOLD, 17));
        whiteScoreLabel.setForeground(Color.WHITE);
        scorePanel.add(turnLabel);
        scorePanel.add(turnLabel2);
        scorePanel.add(blackScoreLabel);
        scorePanel.add(whiteScoreLabel);
        gameBoardFrame.add(scorePanel);

        resultFrame.setVisible(false);
        resultFrame.setSize(300,130);
        resultFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        resultFrame.setResizable(false);
        resultFrame.setLocationRelativeTo(null);
        resultPanel.setBounds(210,210,320,320);
        resultPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 1000, 0));
        endLabel.setFont(new Font("Arial", Font.BOLD, 40));
        endLabel.setForeground(Color.BLACK);
        winnerLabel.setFont(new Font("Arial", Font.BOLD, 40));
        winnerLabel.setForeground(Color.BLACK);
        resultPanel.add(endLabel);
        resultPanel.add(winnerLabel);
        resultFrame.add(resultPanel);
    }

    ActionListener action4Btn = new ActionListener() {
        public void actionPerformed(ActionEvent e){
            for (int r = 0; r < 8; r ++){
                for (int c = 0; c < 8; c ++){
                    if (e.getSource() == stoneBtn[r][c] && stoneBtn[r][c].getState() == 3){
                        if (blackPlayer){
                            stoneBtn[r][c].setIcon(blackStone);
                            stoneBtn[r][c].setState(1);
                            TurnGrayToEmpty.turnGrayToEmpty();
                            FindFlipDirection.findFlipDirection(blackPlayer, r, c);
                            Score.setScore();

                            blackPlayer = false;
                            turnLabel2.setText("WHITE");
                            turnLabel2.setForeground(Color.WHITE);

                            FindAvailableDirection.findAvailableDirection(blackPlayer);
                            if (FindAvailableDeeper.availableCoordinate.isEmpty()){
                                blackPlayer = true;
                                FindAvailableDirection.findAvailableDirection(blackPlayer);
                                turnLabel2.setText("BLACK");
                                turnLabel2.setForeground(Color.BLACK);
                            }
                            ShowAvailable.showAvailable();

                            String sendString = Server.sender.setInfo(blackPlayer, r, c);
                            Server.sender.sendInfo(sendString);
                            // for (int i = 0; i < 8; i ++){
                            //     for (int j = 0; j < 8; j ++){
                            //         Server.gameBoard.stoneBtn[i][j].setEnabled(false);
                            //         Client.gameBoard2.stoneBtn[i][j].setEnabled(false);
                            //     }
                            // }
                            TurnGrayToEmpty.turnGrayToEmpty();

                            if (End.isEnd()){
                                int blackScore, whiteScore;
                                String[] bs = blackScoreLabel.getText().split(" ");
                                String[] ws = whiteScoreLabel.getText().split(" ");
                                blackScore = Integer.parseInt(bs[1]);
                                whiteScore = Integer.parseInt(ws[1]);
                                if (blackScore > whiteScore){
                                    winnerLabel.setText("BLACK WIN!");
                                    resultFrame.setVisible(true);
                                }
                                else if (blackScore == whiteScore){
                                    winnerLabel.setText("Draw");
                                    resultFrame.setVisible(true);
                                }
                                else{
                                    winnerLabel.setText("WHITE WIN!");
                                    resultFrame.setVisible(true);
                                }
                            }
                        }

                        else{
                            stoneBtn[r][c].setIcon(whiteStone);
                            stoneBtn[r][c].setState(2);
                            TurnGrayToEmpty.turnGrayToEmpty();
                            FindFlipDirection.findFlipDirection(blackPlayer, r, c);
                            Score.setScore();

                            blackPlayer = true;
                            turnLabel2.setText("BLACK");
                            turnLabel2.setForeground(Color.BLACK);

                            FindAvailableDirection.findAvailableDirection(blackPlayer);
                            if (FindAvailableDeeper.availableCoordinate.isEmpty()){
                                blackPlayer = false;
                                FindAvailableDirection.findAvailableDirection(blackPlayer);
                                turnLabel2.setText("WHITE");
                                turnLabel2.setForeground(Color.WHITE);
                            }
                            ShowAvailable.showAvailable();
                            
                            String sendString = Server.sender.setInfo(blackPlayer, r, c);
                            Server.sender.sendInfo(sendString);
                            // for (int i = 0; i < 8; i ++){
                            //     for (int j = 0; j < 8; j ++){
                            //         Server.gameBoard.stoneBtn[i][j].setEnabled(false);
                            //         Client.gameBoard2.stoneBtn[i][j].setEnabled(false);
                            //     }
                            // }
                            TurnGrayToEmpty.turnGrayToEmpty();

                            if (End.isEnd()){
                                int blackScore, whiteScore;
                                String[] bs = blackScoreLabel.getText().split(" ");
                                String[] ws = whiteScoreLabel.getText().split(" ");
                                blackScore = Integer.parseInt(bs[1]);
                                whiteScore = Integer.parseInt(ws[1]);
                                if (blackScore > whiteScore){
                                    winnerLabel.setText("BLACK WIN!");
                                    resultFrame.setVisible(true);
                                    gameBoardFrame.setVisible(false);
                                }
                                else{
                                    winnerLabel.setText("WHITE WIN!");
                                    resultFrame.setVisible(true);
                                    gameBoardFrame.setVisible(false);
                                }
                            }
                        }   
                    }
                }
            }
        }
    };
  

}
