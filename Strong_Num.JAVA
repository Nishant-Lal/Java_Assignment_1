import java.util.Scanner;

public class Strong_Num {
    static int factorial(int n){
     if(n==0){
        return 1;
     }
     return n*factorial(n-1);   
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        sc.close();
        for(int i=start;i<end+1;i++){
            int a = i;
            int result=0;
            while(a!=0){
                int j = a%10;
                a=a/10;
                result+=factorial(j);
            }
            if(result==i){
                System.out.println(i);
            }
        }
    }
}