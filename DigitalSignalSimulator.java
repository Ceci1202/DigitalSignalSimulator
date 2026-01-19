import java.util.Scanner;

public class DigitalSignalSimulator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of bits: ");
        int n = sc.nextInt();

        int[] signal = new int[n];

        System.out.println("Enter digital signal (0s and 1s):");
        for (int i = 0; i < n; i++) {
            signal[i] = sc.nextInt();
        }

        System.out.println("\nSimulated Digital Signal:");

        for (int i = 0; i < n; i++) {
            if (signal[i] == 1) {
                System.out.println("Time " + i + ": HIGH (5V)");
            } else {
                System.out.println("Time " + i + ": LOW (0V)");
            }
        }

        sc.close();
    }
}

