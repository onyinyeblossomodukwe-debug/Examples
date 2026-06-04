package Examples;

public class LibraryMenber {
    private String memberId;
    private String name;


 // Create getter and setter method

    // Getter
    public String memberId() { 
        return memberId;
      }

      // Getter 
      public String name() {
        return name;
      }
  // Setter
  public void memberId(String memberId) {
    this.memberId = memberId;
    }
 
    // Setter
    public void name(String name) {
        this.name = name;
    }

    public LibraryMenber(String memeberId, String name) {
        this.memberId= memeberId;
        this.name = name;
    }
}
