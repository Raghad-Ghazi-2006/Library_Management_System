package DataStructerProject;
public class BookNode {
    String title;
    String isbn;
    String author;
    int copies;
    int sectionNumber;
    BookNode next;  

    public BookNode(String title, String isbn, String author, int copies, int sectionNumber) {
        this.title = title;
        this.isbn = isbn;
        this.author = author;
        this.copies = copies;
        this.sectionNumber = sectionNumber;
        this.next = null;
    }

    @Override
    public String toString() {
        return "{" + "title=" + title + ", author=" + author + ", sectionNumber=" + sectionNumber + '}';
    }
  
    
}
