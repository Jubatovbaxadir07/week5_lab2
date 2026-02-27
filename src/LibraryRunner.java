public class LibraryRunner {
    public static void main(String[] args) {
        Book book = new Book("Discrete", "Evgeyniy");
        Professor professor = new Professor("Anna");
        LibrarySystem librarySystem = new LibrarySystem();
        librarySystem.checkout(professor, book);

    }
}
