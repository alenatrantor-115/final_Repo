
import java.util.Scanner;


public class Programa {
    public static void main(String[] args) {
        Scanner eyes = new Scanner(System.in);
        int n1 = eyes.nextInt();
        int n2 = eyes.nextInt();
        eyes.close();

        //segunda parte de programa
        int n = n1 + n2;
        System.out.println(n);
    }
}
