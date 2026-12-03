import java.util.Scanner;

public class WeightConverter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Weight Conversion Program");
        System.out.println("1: Convert lbs to kgs");
        System.out.println("2: Convert kgs to lbs");
        System.out.print("Choose an option: ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Enter the weight in lbs: ");
            double weight = scanner.nextDouble();
            System.out.printf("The new weight in kgs is: %.2f\n", weight * 0.453592);
        } else if (choice == 2) {
            System.out.print("Enter the weight in kgs: ");
            double weight = scanner.nextDouble();
            System.out.printf("The new weight in lbs is: %.2f\n", weight * 2.20462);
        } else {
            System.out.println("That was not a valid choice.");
        }

        scanner.close();
    }
}