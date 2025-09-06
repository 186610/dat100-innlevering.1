import java.util.Scanner;

public class trinnskatt {
    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        System.out.println("Vennligst skriv bruttoinntektekten din: ");
        double bruttoInntekt = inputScanner.nextDouble();
        double trinnskatt = 0;

        if (bruttoInntekt <= 217400) {
            trinnskatt = 0;
            System.out.println("Ingen Trinnskatt");
        } 
        else if (bruttoInntekt <= 306050) {
            trinnskatt = (bruttoInntekt - 217401) * 0.017;
        } 
        else if (bruttoInntekt <= 697150) {
            trinnskatt = (bruttoInntekt - 306051) * 0.04 + 
                        (306050 - 217401) * 0.017;
        } 
        else if (bruttoInntekt <= 942400) {
            trinnskatt = (bruttoInntekt - 697151) * 0.137 + 
                        (697150 - 306051) * 0.04 + 
                        (306050 - 217401) * 0.017;
        } 
        else if (bruttoInntekt <= 1410750) {
            trinnskatt = (bruttoInntekt - 942401) * 0.167 + 
                        (942400 - 697151) * 0.137 + 
                        (697150 - 306051) * 0.04 + 
                        (306050 - 217401) * 0.017;
        } 
        else {
            trinnskatt = (bruttoInntekt - 1410751) * 0.177 + 
                        (1410750 - 942401) * 0.167 + 
                        (942400 - 697151) * 0.137 + 
                        (697150 - 306051) * 0.04 + 
                        (306050 - 217401) * 0.017;
        }

        System.out.printf("Du må betale %.2f kr i trinnskatt%n", trinnskatt);
          inputScanner.close();
    }
}
     