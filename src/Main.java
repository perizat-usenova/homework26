import movies.*;

import java.io.IOException;
import java.util.*;


public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main (String[] args){
        List<Movie> loaded;
        try {
            loaded = new MovieLoader().load("src/data/movies.json");
        } catch (IOException | RuntimeException e) {
            System.out.println("Не удалось прочитать файл: " + e.getMessage());
            return;
        }

        MovieCollection collection = new MovieCollection(loaded);
        MovieIndex index = new MovieIndex(collection.getAll());

        while (true) {
          printMenu();
          String userAnswer = sc.nextLine().trim();
          switch (userAnswer) {
            case "1":
                printMovies(collection.getAll());
                break;
            case "2":
                searchByName(collection);
                break;
            case "3":
                sortAll(collection);
                break;
            case "4":
                printAndOfferSort(index.moviesByActor(ask("Имя актёра: ")));
                break;
            case "5":
                printAndOfferSort(index.moviesByDirector(ask("Имя режиссёра: ")));
                break;
            case "6":
                moviesByYear(index);
                break;
            case "7":
                rolesOfActor(index);
                break;
            case "8":
                printAllActors(index);
                break;
            case "0":
                System.out.println("Выход");
                return;
            default:
                System.out.println("Неизвестная команда.");
        }
        }
    }

    private static void printMenu() {
        System.out.println("------- Коллекция фильмов -------");
        System.out.println("1 - Показать все фильмы");
        System.out.println("2 - Поиск по названию");
        System.out.println("3 - Сортировать всю коллекцию");
        System.out.println("4 - Поиск фильма по имени актера");
        System.out.println("5 - Поиск фильма по режиссёрю");
        System.out.println("6 - Поиск фильма по году выпуска");
        System.out.println("7 - Поиск актера и список его фильмов");
        System.out.println("8 - Список всех актеров из всех фильмов и их роли");
        System.out.println("0 - Выход");
        System.out.print("Укажите ваш выбор: ");
    }

    private static String ask(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static void printMovies(List<Movie> list) {
        if (list.isEmpty()) {
            System.out.println("Ничего не найдено.");
            return;
        }
        for (Movie m : list) {
            System.out.println(m);
            System.out.println();
        }
    }

    private static void searchByName(MovieCollection collection) {
        String mode = ask("1 - По полному названию, 2 - По частичному названию: ");
        MovieSearch strategy = mode.equals("1") ? new MovieExactNameSearch() : new MoviePartialNameSearch();
        String query = ask("Название фильма: ");
        printMovies(collection.search(strategy, query));
    }

    private static void sortAll(MovieCollection collection) {
        Comparator<Movie> comparator = askComparator();
        if (comparator == null) {
            System.out.println("Сортировка отменена.");
            return;
        }
        printMovies(collection.sorted(comparator));
    }

    private static void moviesByYear(MovieIndex index) {
        String text = ask("Год выпуска фильма: ");
        try {
            printAndOfferSort(index.moviesByYear(Integer.parseInt(text)));
        } catch (NumberFormatException e) {
            System.out.println("Год должен быть числом.");
        }
    }

    private static void rolesOfActor(MovieIndex index) {
        List<Appearance> list = index.appearancesOf(ask("Имя актёра: "));
        if (list.isEmpty()) {
            System.out.println("Актёр не найден.");
            return;
        }
        for (Appearance a : list) {
            System.out.println(a);
        }
    }

    private static void printAllActors(MovieIndex index) {
        for (Map.Entry<String, Set<String>> e : index.allActorsWithRoles().entrySet()) {
            System.out.println(e.getKey() + " — " + String.join(", ", e.getValue()));
        }
    }

    private static void printAndOfferSort(List<Movie> selection) {
        printMovies(selection);
        if (selection.size() < 2) {
            return;
        }
        String answer = ask("Отсортировать эту выборку? (y/n): ");
        if (answer.equalsIgnoreCase("y")) {
            Comparator<Movie> comparator = askComparator();
            if (comparator != null) {
                printMovies(MovieComparators.sortedCopy(selection, comparator));
            }
        }
    }

    private static Comparator<Movie> askComparator() {
        String field = ask("Сортировать по: 1 - По году выпуска фильма, 2 - по названию фильма" +
                ", 3 - По режиссёру фильма: ");
        Comparator<Movie> comparator;
        switch (field) {
            case "1":
                comparator = MovieComparators.BY_YEAR;
                break;
            case "2":
                comparator = MovieComparators.BY_NAME;
                break;
            case "3":
                comparator = MovieComparators.BY_DIRECTOR;
                break;
            default:
                return null;
        }
        String direction = ask("1 - По возрастанию, 2 - По убыванию: ");
        return direction.equals("2") ? comparator.reversed() : comparator;
    }
}
