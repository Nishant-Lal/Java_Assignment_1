import java.util.Scanner;

public class Num_Guess {
    public static void main(String[] args) {
        int num = 27;
        boolean didntWin = true;
        Scanner sc = new Scanner(System.in);
        for(int i=0;i<5;i++){
            int attempt = sc.nextInt();
            if(attempt==num){
                System.out.println("Congratulations");
                didntWin = false;
                break;
            }
            else if ( attempt>num){
                System.out.println("Too High");
            } 
            else{
                System.out.println("Too Low");
            }
        } 
        sc.close();
        if(didntWin){
            System.out.println("Better Luck Next Time!");
        }
    }
}