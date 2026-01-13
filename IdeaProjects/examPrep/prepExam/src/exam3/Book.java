package exam3;

import java.io.Serializable;

public class Book implements Serializable {
    public String title;
    public String author;
    public int year;
    public boolean available;

    public Book(String t, String a, int y) {
        title = t;
        author = a;
        year = y;
        available = true;
    }
}


