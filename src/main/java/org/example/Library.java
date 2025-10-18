package org.example;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;

    public Library() {
        this.books = new ArrayList<>();
    }

    public void addBook(Book book) {
        if (findBookByIsbn(book.getIsbn()) == null) {
            books.add(book);
            System.out.println("Книга добавлена: " + book.getTitle());
        } else {
            System.out.println("Книга с ISBN " + book.getIsbn() + " уже существует.");
        }
    }

    public boolean borrowBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book != null && book.isAvailable()) {
            book.setAvailable(false);
            System.out.println("Вы взяли книгу: " + book.getTitle());
            return true;
        } else {
            System.out.println("Книга с ISBN " + isbn + " недоступна или не найдена.");
            return false;
        }
    }

    public boolean returnBook(String isbn) {
        Book book = findBookByIsbn(isbn);
        if (book != null && !book.isAvailable()) {
            book.setAvailable(true);
            System.out.println("Книга возвращена: " + book.getTitle());
            return true;
        } else {
            System.out.println("Ошибка возврата книги с ISBN " + isbn + ".");
            return false;
        }
    }

    public void listAvailableBooks() {
        boolean found = false;
        System.out.println("Доступные книги:");
        for (Book book : books) {
            if (book.isAvailable()) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Нет доступных книг.");
        }
    }

    private Book findBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }
}