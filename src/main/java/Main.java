import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/* WYJĄTKI */

class WrongStudentName extends Exception { }

class WrongAge extends Exception { }

class WrongDateOfBirth extends Exception { }

class WrongMenuRange extends Exception { }


/* KLASA MAIN */

public class Main {

    public static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            try {

                int ex = menu();

                switch (ex) {
                    case 1 -> exercise1();
                    case 2 -> exercise2();
                    case 3 -> exercise3();
                    case 0 -> {
                        System.out.println("Koniec programu");
                        return;
                    }
                }

            }

            /* BŁĘDY MENU */
            catch (InputMismatchException e) {
                System.out.println("Błąd: wpisz liczbę!");
                scan.nextLine();
            }

            catch (WrongMenuRange e) {
                System.out.println("Błąd: wybierz 0-3!");
            }

            /* BŁĘDY DANYCH */

            catch (WrongStudentName e) {
                System.out.println("Błędne imię (nie może zawierać spacji)");
            }

            catch (WrongAge e) {
                System.out.println("Błędny wiek (1-99)");
            }

            catch (WrongDateOfBirth e) {
                System.out.println("Błędna data (DD-MM-YYYY)");
            }

            catch (IOException e) {
                System.out.println("Błąd IO");
            }

        }
    }


    /* MENU */

    public static int menu() throws WrongMenuRange {

        System.out.println("\nWciśnij:");
        System.out.println("1 - dodaj studenta");
        System.out.println("2 - wypisz studentów");
        System.out.println("3 - wyszukaj studenta");
        System.out.println("0 - wyjście");

        int choice = scan.nextInt();

        if (choice < 0 || choice > 3)
            throw new WrongMenuRange();

        return choice;
    }


    /* WCZYTYWANIE IMIENIA */

    public static String ReadName() throws WrongStudentName {

        scan.nextLine();

        System.out.print("Podaj imię: ");
        String name = scan.nextLine();

        if (name.contains(" "))
            throw new WrongStudentName();

        return name;
    }


    /* WCZYTYWANIE WIEKU */

    public static int ReadAge() throws WrongAge {

        System.out.print("Podaj wiek: ");
        int age = scan.nextInt();

        if (age < 1 || age > 99)
            throw new WrongAge();

        return age;
    }


    /* WCZYTYWANIE DATY */

    public static String ReadDate() throws WrongDateOfBirth {

        scan.nextLine();

        System.out.print("Podaj datę (DD-MM-YYYY): ");
        String date = scan.nextLine();

        if (!date.matches("\\d{2}-\\d{2}-\\d{4}"))
            throw new WrongDateOfBirth();

        return date;
    }


    /* ĆWICZENIE 1 */

    public static void exercise1()
            throws IOException, WrongStudentName, WrongAge, WrongDateOfBirth {

        String name = ReadName();
        int age = ReadAge();
        String date = ReadDate();

        Student s = new Student(name, age, date);

        new Service().addStudent(s);

        System.out.println("Student dodany!");
    }


    /* ĆWICZENIE 2 */

    public static void exercise2() throws IOException {

        var students = new Service().getStudents();

        for (Student s : students) {
            System.out.println(s.toString());
        }
    }


    /* ĆWICZENIE 3 */

    public static void exercise3() throws IOException {

        scan.nextLine();

        System.out.print("Podaj imię: ");
        String name = scan.nextLine();

        Student s = new Service().findStudentByName(name);

        if (s == null)
            System.out.println("Nie znaleziono");
        else {
            System.out.println("Znaleziono:");
            System.out.println(s.toString());
        }
    }

}
