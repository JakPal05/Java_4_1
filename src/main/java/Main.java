import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      Scanner scanner = new Scanner(System.in);

      System.out.println("Podaj imię studenta:");
      String name = scanner.nextLine();

      System.out.println("Podaj wiek studenta:");
      int age = scanner.nextInt();

      s.addStudent(new Student(name, age));
      System.out.println("Student został dodany do bazy. :) ");

      scanner.close();
    } catch (IOException e) {
      System.out.println("Błąd operacji na pliku: " + e.getMessage());
    }
  }
}