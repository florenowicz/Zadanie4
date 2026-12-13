import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    Service s = new Service();
    Scanner scanner = new Scanner(System.in);
    boolean running = true;

    while (running) {
      System.out.println("\n--- MENU ---");
      System.out.println("1. Dodaj nowego studenta");
      System.out.println("2. Wypisz wszystkich studentów");
      System.out.println("0. Wyjdź");
      System.out.print("Wybierz opcję: ");

      int choice = scanner.nextInt();
      scanner.nextLine(); // czyści znak nowej linii po liczbie

      try {
        switch (choice) {
        case 1:
            System.out.print("Podaj imię: ");
            String name = scanner.nextLine();
            System.out.print("Podaj nazwisko: ");
            String lastName = scanner.nextLine();
            System.out.print("Podaj wiek: ");
            int age = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Podaj datę urodzenia (np. 2002-05-14): ");
            String birthDate = scanner.nextLine();

            s.addStudent(new Student(name, lastName, age, birthDate));
            System.out.println("Student dodany.");
            break;

          case 2:
            var students = s.getStudents();
            System.out.println("\nLista studentów:");
            for (Student current : students) {
              System.out.println(current.ToString());
            }
            break;

          case 0:
            running = false;
            break;

          default:
            System.out.println("Nieznana opcja.");
        }
      } catch (IOException e) {
        System.out.println("Błąd operacji na pliku: " + e.getMessage());
      }
    }

    scanner.close();
  }
}