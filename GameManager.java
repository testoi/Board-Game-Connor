import java.util.Scanner;

public class GameManager{
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    GameBoard board = new GameBoard(18,14);
    boolean gameOver = false;
    while (!gameOver){
      board.displayGrid();
      System.out.println("do you want to dig: (1) or Place a flag (2)");
      int userInput = scan.nextInt();
      System.out.println("what tile do you want to dig: (format: width height)");
      int i = scan.nextInt();
      int j = scan.nextInt();
      if (userInput != 1 && userInput !=2 && i > 0 && i <= 18 && j > 0  && j <= 14) {
        System.out.println("enter a valid number next time.");
      }
      else if (userInput == 1) {
          /* temp patch so code compiles
          if (board.digCell(i, j)){
            System.out.println("Game Over You Isha'd");
          }
          */
      }
      else if (userInput == 2) {
          board.markCell(i, j);
      }
    }
  }
}
