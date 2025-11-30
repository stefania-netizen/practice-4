public class Reader {
    private String fullName;
    private String libraryCardNumber;
    private String faculty;
    private String birthDate;
    private String phone;

    public Reader(String fullName, String libraryCardNumber, String faculty, String birthDate, String phone) {
        this.fullName = fullName;
        this.libraryCardNumber = libraryCardNumber;
        this.faculty = faculty;
        this.birthDate = birthDate;
        this.phone = phone;
    }

    // takeBook с количеством книг
    public void takeBook(int bookCount) {
        System.out.println(fullName + " взял " + bookCount + " книги");
    }

    // takeBook с названиями книг
    public void takeBook(String... bookTitles) {
        System.out.print(fullName + " взял книги: ");
        for (int i = 0; i < bookTitles.length; i++) {
            System.out.print(bookTitles[i]);
            if (i < bookTitles.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // takeBook с объектами Book
    public void takeBook(Book... books) {
        System.out.print(fullName + " взял книги: ");
        for (int i = 0; i < books.length; i++) {
            System.out.print(books[i].getTitle());
            if (i < books.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // returnBook с количеством книг
    public void returnBook(int bookCount) {
        System.out.println(fullName + " вернул " + bookCount + " книги");
    }

    // returnBook с названиями книг
    public void returnBook(String... bookTitles) {
        System.out.print(fullName + " вернул книги: ");
        for (int i = 0; i < bookTitles.length; i++) {
            System.out.print(bookTitles[i]);
            if (i < bookTitles.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // returnBook с объектами Book
    public void returnBook(Book... books) {
        System.out.print(fullName + " вернул книги: ");
        for (int i = 0; i < books.length; i++) {
            System.out.print(books[i].getTitle());
            if (i < books.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Геттеры
    public String getFullName() { return fullName; }
    public String getLibraryCardNumber() { return libraryCardNumber; }
    public String getFaculty() { return faculty; }
    public String getBirthDate() { return birthDate; }
    public String getPhone() { return phone; }
}