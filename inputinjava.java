import java.util.*;

public class inputinjava{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age:");
        int a = sc.nextInt();

        sc.nextLine();
        System.out.println("eneter your name");
        String b = sc.nextLine();
        

        System.out.printf("%d %s", a, b);

    }
    

}