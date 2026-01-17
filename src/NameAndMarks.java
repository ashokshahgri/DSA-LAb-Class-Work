import java.util.Scanner;

public class NameAndMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        System.out.println("Hello " + name + ", your marks are " + marks);

    }
}