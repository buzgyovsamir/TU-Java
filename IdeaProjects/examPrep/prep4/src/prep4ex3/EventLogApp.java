package prep4ex3;

import java.util.Scanner;

public class EventLogApp {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        EventLog log = new EventLog();
        int choice;

        do {
            printMenu();
            choice = readInt("Избор: ");

            try {
                switch (choice) {
                    case 1 -> {
                        String text = readLine("Въведете събитие: ");
                        log.addEvent(text);
                        System.out.println("OK: добавено.");
                    }
                    case 2 -> log.print();
                    case 3 -> {
                        int idx = readInt("Индекс за редакция: ");
                        String newText = readLine("Нов текст: ");
                        log.editEvent(idx, newText);
                        System.out.println("OK: редактирано.");
                    }
                    case 4 -> {
                        int idx = readInt("Индекс за премахване: ");
                        log.deleteEvent(idx);
                        System.out.println("OK: премахнато.");
                    }
                    case 5 -> {
                        System.out.println("Брой събития: " + log.getCountEvents());
                    }
                    case 0 -> System.out.println("Изход...");
                    default -> System.out.println("Невалиден избор.");
                }
            } catch (EventLogFullException | EmptyEventException | EventNotFoundException e) {
                System.out.println("Грешка: " + e.getMessage());
            }
            System.out.println();

        } while (choice != 0);
    }

    private static void printMenu() {
        System.out.println("===== MENU EventLog =====");
        System.out.println("1. Добави събитие");
        System.out.println("2. Печат на всички събития");
        System.out.println("3. Редактирай събитие (по индекс)");
        System.out.println("4. Премахни събитие (по индекс)");
        System.out.println("5. Показвай брой събития");
        System.out.println("0. Изход");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Моля въведете цяло число.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }
}
