import java.util.Scanner;
public class ConsoleIO {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Mark: ");
        if (!sc.hasNextInt()) { System.out.println("Invalid mark"); return; }
        int mark = sc.nextInt();
        System.out.printf("Name: %s, mark: %d%n", name, mark);
    }
}
