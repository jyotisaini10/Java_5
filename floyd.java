import java.util.Scanner;

public class floyd {
    public static void main(String[] args) {

        int n,count=0;
        System.out.println("Enter the number:");
        Scanner sc = new Scanner(System.in);
        n= sc.nextInt();

        for(int i=1; i<=n; i++){
            for(int j=1; j<=i;j++){
                count++;
                System.out.print(count+" ");
                 
            }
            System.out.println(" ");
           
        }
        sc.close();
    }
}
