package Examples;

public class Main {
    
    public static void main(String[] args) {
        Library library = new Library("Patience",  "Blossom", "204_23", true);
        library.displayDetails();
        StudentMember member = new StudentMember("1001", "Blossom");
         library.borrowBook(library);
    
    }

    
}
