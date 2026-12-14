/*
 * Problem 1: Escape Room
 *
 * V1.0
 * 10/10/2019
 * Copyright(c) 2019 PLTW to present. All rights reserved
 */
import java.util.Scanner;


/**
 * Create an escape room game where the player must navigate
 * to the other side of the screen in the fewest steps, while
 * avoiding obstacles and collecting prizes.
 */
public class EscapeRoom
{
  /* TO-DO: Process game commands from user input:
      right, left, up, down: move player size of move, m, if player try to go off grid or bump into wall, score decreases
      jump over 1 space: player cannot jump over walls
      pick up prize: score increases, if there is no prize, penalty
      help: display all possible commands
      end: reach the far right wall, score increase, game ends, if game ends without reaching far right wall, penalty
      replay: shows number of player steps and resets the board, player or another player can play the same board
       
      if player land on a trap, spring a trap to increase score: the program must first check if there is a trap, if none exists, penalty
      Note that you must adjust the score with any method that returns a score
      Optional: create a custom image for player - use the file player.png on disk
    */


  public static void main(String[] args)
  {      
    // welcome message
    System.out.println("Welcome to EscapeRoom!");
    System.out.println("Get to the other side of the room, avoiding walls and invisible traps,");
    System.out.println("pick up all the prizes.\n");
   
    GameGUI game = new GameGUI();
    game.createBoard();


    // size of move
    int m = 60;
    // individual player moves
    int px = 0;
    int py = 0;
   
    int score = 0;
    int moves = 0; // tracks the player movement


    Scanner in = new Scanner(System.in);
 
    // set up game
    boolean play = true;
    while (play)
    {
      // get user command and validate
      System.out.println("Current Score: " + score); // quality of life feature to show the player their scores at all times
      System.out.print("Enter command:");
      String input = in.nextLine();


      /* process user commands*/
      // basic player movement (right, left, up, down)
      if (input.equals("right") || input.equals("r"))
      {
        score += game.movePlayer(m, 0);
        moves++;
      }
      else if (input.equals("left") || input.equals("l"))
      {
        score += game.movePlayer(-m, 0);
        moves++;
      }
      else if (input.equals("up") || input.equals("u"))
      {
        score += game.movePlayer(0, -m);
        moves++;
      }
      else if (input.equals("down") || input.equals("d"))
      {
        score += game.movePlayer(0, m);
        moves++;
      }


      // player jump movement
      else if (input.equals("jump") || input.equals("jr"))
      {
        score += game.movePlayer(2 * m, 0);
        moves++;
      }
      else if (input.equals("jumpleft") || input.equals("jl"))
      {
        score += game.movePlayer(-2 * m, 0);
        moves++;
      }
      else if (input.equals("jumpup") || input.equals("ju"))
      {
        score += game.movePlayer(0, -2 * m);
        moves++;
      }
      else if (input.equals("jumpdown") || input.equals("jd"))
      {
        score += game.movePlayer(0, 2 * m);
        moves++;
      }


      // pick up prize
      else if (input.equals("pickup") || input.equals("p"))
      {
        score += game.pickupPrize();
      }


      // spring a trap (checks if a trap alreasy exists before springing)
      else if (input.equals("spring") || input.equals("s"))
      {
        if (game.isTrap(0, 0))
        {
          score += game.springTrap(0, 0);
        }
        else
        {
          score -= 5;
        }
      }


      // help menu
      else if (input.equals("help") || input.equals("?"))
      {
        System.out.println("Valid commands:");
        System.out.println("Move: right (r), left (l), up (u), down (d)");
        System.out.println("Jump: jump (jr), jumpleft (jl), jumpup (ju), jumpdown (jd)");
        System.out.println("Actions: pickup (p), spring (s), replay, help (?), end/quit (q)");
      }


      // replay board
      else if (input.equals("replay"))
      {
        System.out.println("Current score: " + score);
        System.out.println("Steps taken: " + game.getSteps());
        score += game.replay();
        moves = 0;
      }


      // end game
      else if (input.equals("end") || input.equals("quit") || input.equals("q"))
      {
        play = false;
      }


      // invalid input (removes a point when an invalid command in entered)
      else
      {
        System.out.println("Invalid command.");
        score -= 1;
      }
    }


    score += game.endGame();


    System.out.println("score=" + score);
    System.out.println("steps=" + game.getSteps());
  }
}
