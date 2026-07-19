import java.util.Scanner;

public class Evenodd{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int N =  sc.nextInt();
        sc.close();
        for(int i=1;i<N+1;i++){
            System.out.print(i);
            if(i%2==0){
                System.out.print("- Even");
            }
        else{
            System.err.print("- Odd");
        }
        System.out.println();
        }  
    }
}