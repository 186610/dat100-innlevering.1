import java.util.Scanner;

public class karakterskala {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);

        for (int i = 0; i < 10; i++) {
            System.out.println("Vennligst skriv inn poengsum: ");
            int poengsum = inputScanner.nextInt();

            if (poengsum >= 90 && poengsum <= 100) {
                System.out.println("A");
            } else if (poengsum >= 80 && poengsum <= 89) {
                System.out.println("B");
            } else if (poengsum >= 60 && poengsum <= 79) {
                System.out.println("C");
            } else if (poengsum >= 50 && poengsum <= 59) {
                System.out.println("D");
            } else if (poengsum >= 40 && poengsum <= 49) {
                System.out.println("E");
            } else if (poengsum >= 0 && poengsum <= 39) {
                System.out.println("F");
            } else {
                System.out.println("Ugyldig poengsum");
            }
        }

        inputScanner.close();
    }
}