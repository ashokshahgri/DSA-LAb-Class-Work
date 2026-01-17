import java.util.Scanner;

public class ArrayOfNames {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of names: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline
        String[] names = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.nextLine();
        }
        System.out.println("Names with indices:");
        for (int i = 0; i < n; i++) {
            System.out.println(i + ": " + names[i]);
        }

    }
}