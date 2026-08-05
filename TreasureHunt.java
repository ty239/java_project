import java.util.Random ; 
import java.util.Scanner ;

public class TreasureHunt {

    static final int MAPWIDTH = 48 ; // ALl consts need to be in gobal Scope
                                                
    public static String renderMap(int playerPosition, int treasurePosition) {
        String result = "|" ; // used to build and consturt the map
        for ( int i = 0 ; i < MAPWIDTH ; i++ ) { 
            if (i == playerPosition) {
                result += "@" ;
            } else if (i == treasurePosition) {
                result += "$" ;
            } else {
                result += "." ;
            }
        }
        result += "|" ;
        return result ;
    }

   public static void updateScreen(int treasurePosition, int playerPosition, int score ) {
       System.out.printf("%-25s%25s%n", "Treasure Hunt", "Score: " + score) ; //// "%-25s" = aligns a string 25 spaces from left to rii
       System.out.println(renderMap(playerPosition, treasurePosition)) ; 
       System.out.println("J: Move left, L: Move right, Q: Quit") ;          
   }

    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in) ;
     String input = "" ;
     Random rand = new Random() ;
     int playerPosition = 0 ;
     int score = 0 ;
     int treasurePosition = 0 ;
     treasurePosition = rand.nextInt(MAPWIDTH) ;  // the postion can only be on 0 -47 postion
      while ( playerPosition == treasurePosition ){
            treasurePosition = rand.nextInt(MAPWIDTH) ; // 
      }
      while (true) { 
        updateScreen(treasurePosition, playerPosition, score) ;
            System.out.print("> ") ;
              input = scanner.nextLine() ;
        if(input.equals("Q")){
           System.out.println("Goodbye.") ;
            break ;                       // get out the game          
        }else if (input.equals("J")){
            if (playerPosition > 0){  // you cant go back from anything less then 0 that means your out of bounds
                playerPosition-- ;    
            }
        }else if (input.equals("L")){
            if (playerPosition < MAPWIDTH - 1) {  // the line takes in 47 so you cant have 48 people
        playerPosition++ ;
           }
        }
        else{
        System.out.println("Invalid choice.") ;
        }
           if (playerPosition ==treasurePosition ){
            score++ ; 
                   treasurePosition = rand.nextInt(MAPWIDTH) ; 
           while (treasurePosition == playerPosition) {       //If the treasure landed on the player, pick again. Keep picking until it's somewhere else  
                   treasurePosition = rand.nextInt(MAPWIDTH) ;
    }
  }               
      }
        }
    }

