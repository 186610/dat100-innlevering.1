import java.util.Scanner;

public class fakultet {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        System.out.print("Skriv inn et heltall n > 0:  ");
        int n = inputScanner.nextInt();  // Changed 'input' to 'inputScanner'

        int fakultet = 1;
        for (int i = 1; i <= n; i++) {
            fakultet *= i;
        }

        System.out.println(n + "! = " + fakultet);

        inputScanner.close();
    }
}