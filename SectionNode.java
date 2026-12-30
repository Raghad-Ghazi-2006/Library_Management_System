package DataStructerProject;

public class SectionNode {

    String name;
    BookLinkedList books;
    SectionNode next;

    public SectionNode(String name) {
        this.name = name;
        this.books = new BookLinkedList();
        this.next = null;

    }

}
