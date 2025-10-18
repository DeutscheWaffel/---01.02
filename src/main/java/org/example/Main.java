package org.example;

import java.util.Scanner;

class main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Меню библиотеки ---");
            System.out.println("1. Добавить книгу");
            System.out.println("2. Взять книгу");
            System.out.println("3. Вернуть книгу");
            System.out.println("4. Показать доступные книги");
            System.out.println("0. Выйти");
            System.out.print("Выберите действие: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите название: ");
                    String title = scanner.nextLine();
                    System.out.print("Введите автора: ");
                    String author = scanner.nextLine();
                    System.out.print("Введите ISBN: ");
                    String isbn = scanner.nextLine();

                    library.addBook(new Book(title, author, isbn));
                    break;

                case 2:
                    System.out.print("Введите ISBN книги: ");
                    isbn = scanner.nextLine();
                    library.borrowBook(isbn);
                    break;

                case 3:
                    System.out.print("Введите ISBN книги: ");
                    isbn = scanner.nextLine();
                    library.returnBook(isbn);
                    break;

                case 4:
                    library.listAvailableBooks();
                    break;

                case 0:
                    System.out.println("Выход из программы.");
                    break;

                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        } while (choice != 0);
        scanner.close();
    }
}