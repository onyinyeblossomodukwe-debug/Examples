package Examples;

public class Library extends LibraryItem {
    String title;
    String author;
    String isbn;
    boolean isAvailable;
     
    // Create getter and setter method

    // Getter
      public String gettitle() { 
        return title;
      }

    // Getter
    public String getauthor() {
        return author;
    }

   // Getter
   public String getisbn() {
    return isbn;
   }
   
   // Setter
   public void settitle(String title) {
   this.title = title;
   }

   // Setter
   public void setauthor(String author) {
    this.author = author;
   }

   // Setter 
   public void setisbn(String isbn) {
    this.isbn = isbn;
   }
    public Library(String title, String author, String isbn, boolean isAvailable) {
      this.title = title;
      this.author = author;
      this.isbn = isbn;
      this.isAvailable = isAvailable;
    }
      public void displayDetails() {
         System.out.println("Book Title: " + title + " Author: " + author + " ISBN: " + isbn);
             }  
            
            public static void main(String[] args) {
                Library lib = new Library("Patience",  "Blossom", "204_23", false);
                lib.displayDetails();
            }

            @Override
            void borrowItem() {
              if(isAvailable) {
                isAvailable = false;
                System.out.print("Book borrowed");
              } else {
                System.out.print("Book not available");
              }

              
            } 

            public void borrowBook(Library book) {
             book.borrowItem();
            }




    }

