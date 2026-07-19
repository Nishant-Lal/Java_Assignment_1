import java.util.Scanner;

public class Prime_Num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        sc.close();
        for(int i=start;i<end+1;i++){
            boolean isIt=true;
            for(int j=2;j<i;j++){
                if(i%j==0){
                    isIt = false;
                    break;
                } 
            }
            if(isIt){
                System.out.println(i);
            }
        }
    }
}