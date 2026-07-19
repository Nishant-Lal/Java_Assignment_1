import java.util.Scanner;

public class Multiplication_table{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n= sc.nextInt();
        sc.close();
        int i=1;
        while(i<11){
            System.out.println(n+" x "+i+" = "+n*i);
            i++;
        }
    }
}