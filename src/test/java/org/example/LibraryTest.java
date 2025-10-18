package org.example;

import org.example.Library;
import org.example.Book;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LibraryTest {

    private Library library;
    private Book book1;
    private Book book2;

    @BeforeMethod
    public void setUp() {
        library = new Library();
        book1 = new Book("Белые Ночи", "Достоевский", "237890");
        book2 = new Book("Братья Карамазовы", "Достоевский", "435467");
    }

    @Test
    public void testAddBook() {
        library.addBook(book1);
        boolean result = library.borrowBook("237890");
        Assert.assertTrue(result, "Книга должна быть успешно добавлена и доступна для взятия");
    }

    @Test
    public void testBorrowBookNotFound() {
        boolean result = library.borrowBook("999");
        Assert.assertFalse(result);
    }

    @Test
    public void testBorrowBookSuccessfully() {
        library.addBook(book1);
        boolean result = library.borrowBook("237890");
        Assert.assertTrue(result, "Книга должна быть успешно взята");
        boolean secondBorrow = library.borrowBook("237890");
        Assert.assertFalse(secondBorrow, "Книга не должна быть доступна для повторного взятия");
    }

    @Test
    public void testReturnBook() {
        library.addBook(book1);
        library.borrowBook("237890");
        boolean result = library.returnBook("237890");
        Assert.assertTrue(result, "Книга должна быть успешно возвращена");
        boolean canBorrowAgain = library.borrowBook("237890");
        Assert.assertTrue(canBorrowAgain, "После возврата книга должна быть снова доступна");
    }

    @Test
    public void testAddDuplicateBook() {
        library.addBook(book1);
        library.addBook(book1); 
        boolean result = library.borrowBook("237890");
        Assert.assertTrue(result, "Книга должна быть доступна только один раз");
        boolean secondBorrow = library.borrowBook("237890");
        Assert.assertFalse(secondBorrow, "Книга не должна быть доступна для повторного взятия");
    }
}
