package DataStructerProject;

public class BorrowingCartList {

    int size;
    BookNode head;
    BookNode tail;
    final int MAX = 3;

    public BorrowingCartList() {
        size = 0;
        head = null;
        tail = null;
    }
    public boolean addBook(BookNode b) {
        if (b == null || b.isbn == null || size == MAX || findBook(b.isbn) != null) {
            return false;
        }
        if (head == null) {
            BookNode temp = new BookNode(b.title, b.isbn, b.author, 1, b.sectionNumber);
            head = temp;
            tail = temp;

        } else {
            BookNode temp = new BookNode(b.title, b.isbn, b.author, 1, b.sectionNumber);
            tail.next = temp;
            tail = temp;
        }
        size++;
        return true;

    }
    public BookNode returnBook(String isbn) {
        BookNode removed=null;
        if (isbn == null || size == 0 || findBook(isbn) == null) {
            return removed;
        } else {
            if (head == tail) {
                removed=head;
                head = null;
                tail = null;
                size--;
                return removed;
            } else {
                BookNode cur = head;
                BookNode beforcur = null;
                while (cur != null) {
                    if (cur.isbn.equals(isbn) && cur.next == null) {
                        removed=cur;
                        beforcur.next = beforcur.next.next;
                        tail = beforcur;
                        tail.next = null;
                        cur.next = null;
                        size--;
                        return removed;
                    } else {
                        if (cur.isbn.equals(isbn) && beforcur == null) {
                            removed=cur;
                            head = head.next;
                            cur.next = null;
                            size--;
                            return removed;
                        } else if (cur.isbn.equals(isbn) && beforcur != null) {
                            removed=cur;
                            beforcur.next = cur.next;

                            if (cur == tail) {
                                tail = beforcur;
                            }

                            cur.next = null;
                            size--;
                            return removed;
                        }
                    }
                    beforcur = cur;
                    cur = cur.next;
                }
            }

        }
        return removed;
    }
    public BookNode findBook(String isbn) {

        BookNode current = head;

        while (current != null) {

            if (current.isbn.equals(isbn)) {
                return current;
            }

            current = current.next;
        }

        return null;
    }
}
