import java.sql.SQLOutput;
import java.util.Scanner;

public class git checkMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Wpisz imię i nazwisko");
        String name = scanner.nextLine();
        System.out.println("Podaj wiek");
        int age = scanner.nextInt();
        System.out.println("Witaj " + name + ". Za " + (18 - age) + " lata będę miał 18 lat!");
//        Na branchu o nazwie 'task' w następnej linii pobierz od użytkownika i wydrukuj pierwszą rzecz, jaką chce robić po uzyskaniu pełnoletności
//        Wydrukuj informację do czego służy kompilator.
//        Wydrukuj informację jakich skrótów użyjesz do zduplikowania fragmentu kodu oraz zaimportowania biblioteki.

//        Po zakończeniu działań w klasie Main i RubInfo dołącz brancha 'task' do 'master' i zaktualizuj GitHuba
        System.out.println("Po uzyskaniu pelnoletnosci chce jedzic samochodem");
        System.out.println("do zduplikowania fragmentu słuzy Ctrl + c ");
    }
}

