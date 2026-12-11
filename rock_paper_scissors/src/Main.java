import java.util.*;
void main() {
    int computerSelection = (int) (Math.random() * 3) + 1;
    int player;
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a number: ");
    player = sc.nextInt();
    if(computerSelection == player) {
        System.out.println("You selected " + player + " the computer selected " +  computerSelection +
                "\n It is a draw");
    }else if((computerSelection == 1 && player == 2) ||
             (computerSelection == 2 && player == 3) ||
             (computerSelection == 3 && player == 1)) {
        System.out.println("You selected " + player + " the computer selected " +  computerSelection +
                "\n you win!");
    }else{
        System.out.println("You selected " + player + " the computer selected " +  computerSelection +
                "\n You lost, try again");
    }
}
