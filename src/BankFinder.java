import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Scanner;

public class BankFinder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first three digits of your bank account: ");
        String code = scanner.nextLine().trim();

        String urlString = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";

        try (BufferedReader br = new BufferedReader(new InputStreamReader(new URL(urlString).openStream()))) {
            String line;
            boolean found = false;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                if (line.startsWith(code)) {
                    String[] parts = line.split("\\s+", 3);
                    String abbreviatedBankNumber = parts[0];
                    String abbreviation = parts.length > 1 ? parts[1] : "";
                    String bankName = parts.length > 2 ? parts[2] : "";

                    System.out.println("Abbreviated bank number: " + abbreviatedBankNumber);
                    System.out.println("Bank abbreviation: " + abbreviation);
                    System.out.println("Bank name: " + bankName);

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("No bank found with the code: " + code);
            }
        } catch (Exception e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }
    }
}
