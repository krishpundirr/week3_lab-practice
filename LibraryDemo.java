class Book {
    private String bookId, title, author;
    private boolean isAvailable;
    private static int totalBooks = 0, availableBooks = 0;
    private static int counter = 1;

    public Book(String title, String author) {
        this.bookId = generateBookId();
        this.title = title;
        this.author = author;
        this.isAvailable = true;
        totalBooks++;
        availableBooks++;
    }

    public void issueBook() { if (isAvailable) { isAvailable = false; availableBooks--; } }
    public void returnBook() { if (!isAvailable) { isAvailable = true; availableBooks++; } }
    public void displayBookInfo() { System.out.println(bookId + " " + title + " by " + author + " Available:" + isAvailable); }
    public static String generateBookId() { return "B" + String.format("%03d", counter++); }
}

class Member {
    private String memberId, memberName;
    private String[] booksIssued = new String[5];
    private int bookCount = 0;
    private static int counter = 1;

    public Member(String name) {
        this.memberId = "M" + String.format("%03d", counter++);
        this.memberName = name;
    }

    public void borrowBook(Book book) {
        if (bookCount < 5) {
            book.issueBook();
            booksIssued[bookCount++] = book.toString();
        }
    }

    public void returnBook(String bookId, Book[] books) {
        for (Book b : books) if (b != null && b.toString().contains(bookId)) b.returnBook();
    }
}

class LibraryDemo {
    public static void main(String[] args) {
        Book[] books = { new Book("Java", "James"), new Book("Python", "Guido") };
        Member m = new Member("Alice");
        m.borrowBook(books[0]);
        for (Book b : books) b.displayBookInfo();
        m.returnBook("B001", books);
        for (Book b : books) b.displayBookInfo();
    }
}
