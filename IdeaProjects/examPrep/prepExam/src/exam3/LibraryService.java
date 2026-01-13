package exam3;
import java.io.*;
import java.util.*;

public class LibraryService {
    private List<User> users;
    private List<Book> books;

    public LibraryService() {
        users = loadUsers();
        books = loadBooks();
    }

    private List<User> loadUsers() {
        try (ObjectInputStream o =
                     new ObjectInputStream(new FileInputStream("users.bin"))) {

            return (List<User>) o.readObject();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
    private List<Book> loadBooks() {
        try (ObjectInputStream o =
                     new ObjectInputStream(new FileInputStream("books.bin"))) {

            return (List<Book>) o.readObject();

        } catch (Exception e) {
            return new ArrayList<>();
        }
    }


    private void saveUsers() throws IOException {
        ObjectOutputStream o =
                new ObjectOutputStream(new FileOutputStream("users.bin"));
        o.writeObject(users);
        o.close();
    }

    private void saveBooks() throws IOException {
        ObjectOutputStream o =
                new ObjectOutputStream(new FileOutputStream("books.bin"));
        o.writeObject(books);
        o.close();
    }


    public synchronized void register(User u) throws IOException, CredentialsException {
        users.add(u);
        saveUsers();
    }

    public synchronized User login(String u, String p) throws CredentialsException {
        for (User x : users)
            if (x.getUsername().equals(u) && x.checkPassword(p))
                return x;
        return null;
    }

    public synchronized void addBook(Book b, User u) throws IOException {
        if (u.getType() == UserType.LIBRARIAN){
        books.add(b);
        saveBooks();}
    }

    public synchronized void removeBook(String title, User u) throws IOException {
        Book book = null;
        for(Book b : books){
            if(b.title.equals(title)){
                book = b;
            }
        }

        if(u.getType() == UserType.LIBRARIAN){
            books.remove(book);
        }
    }

    public synchronized List<Book> availableBooks() {
        List<Book> r = new ArrayList<>();
        for (Book b : books)
            if (b.available) r.add(b);
        return r;
    }

    public synchronized void borrow(String title,User u) throws IOException, CredentialsException {
        for (Book b : books) {
            if (b.title.equals(title) && b.available && u.getType() == UserType.READER) {
                b.available = false;
                saveBooks();
                return;
            }
        }
        throw new CredentialsException("Book not available");
    }
}

