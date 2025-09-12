import java.util.Scanner;
public class InputDemo {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter your name:");
        String name=scanner.nextLine();

        System.out.println("Masukan umur anda: ");
        int umur = scanner.nextInt();
        System.out.println("Hello " + name +", umur anda: " + umur +"tahun.");
    }

}