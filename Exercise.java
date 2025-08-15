package fc1_code;
import java.util.Scanner;
public class Exercise {
        public static void main(String[] args) {
         try (Scanner scanner = new Scanner(System.in)) 
        {
            System.out.print("Nhap ten cua ban: ");
            String name = scanner.nextLine();
            System.out.print("Nhap tuoi cua ban: ");
            int age = scanner.nextInt();          
            System.out.println("Hello " + name + ", you are " + age + " years old.");
        }
    }
  }