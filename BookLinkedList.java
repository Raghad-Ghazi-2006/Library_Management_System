package DataStructerProject;

public class BookLinkedList {

    int size;
    BookNode head;
    BookNode tail;

    public BookLinkedList() {
        this.size = 0;
        this.head = null;
        this.tail = null;
    }

    public boolean addBook(BookNode b) {

        if (findBook(b.isbn) != null) {
            return false;
        }

        if (head == null) {//ما عندي ولا كتاب فما بهتم بالترتيب
            head = b;
            tail = b;
            b.next = null;
            size++;
            return true;
        } else {//عندي كتب سابقة فلازم نراعي الترتيب
            BookNode cur = head;
            BookNode beforecur = null;
            while (cur != null) {
                if (cur.title.compareToIgnoreCase(b.title) > 0) {//بمشي لحد ما الاقي عنوان اكبر من عنوان الكتاب يلي بدي اضيفه فلضيف الكتاب قبله
                    if (beforecur == null) {
                        head = b;
                        b.next = cur;
                        size++;
                        return true;
                    } else {
                        beforecur.next = b;
                        beforecur = b;
                        beforecur.next = cur;
                        size++;
                        return true;
                    }
                } else if (cur.title.compareToIgnoreCase(b.title) == 0) {//اذا كانوا كتابين نفس العنوان بضيف حسب  isban

                    int compareISBN = b.isbn.compareTo(cur.isbn);

                    if (compareISBN < 0) {
                        if (beforecur == null) {
                            head = b;
                        } else {
                            beforecur.next = b;
                        }

                        b.next = cur;
                        size++;
                        return true;
                    }
                }
                beforecur = cur;
                cur = cur.next;
            }
            //اذا خلصت الليست وهو مالقي عنوان اكبر منه بكون هو اكبر عنوا فبنضيفه في الاخر او اذا ما لقي نفس عنوانه ولا عنوان اكبر نه
            beforecur.next = b;
            tail = b;
            b.next = null;
            size++;
            return true;

        }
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
    public boolean deleteBook(String isbn) {
        if (isbn == null || size == 0 || findBook(isbn) == null) {
            return false;
        } else {
            if (head == tail) {
                head = null;
                tail = null;
                size--;
                return true;
            } else {
                BookNode cur = head;
                BookNode beforcur = null;
                while (cur != null) {
                    if (cur.isbn.equals(isbn) && cur.next == null) {// اذا بدي احذف العنصر الاخير

                        beforcur.next = beforcur.next.next;
                        tail = beforcur;
                        tail.next = null;
                        cur.next = null;
                        size--;
                        return true;
                    } else {
                        if (cur.isbn.equals(isbn) && beforcur == null) {// اذا بدي احذف العنصر الاول 
                            head = head.next;
                            cur.next = null;
                            size--;
                            return true;
                        } else if (cur.isbn.equals(isbn) && beforcur != null) {      // اذا بدي احذف العنصر من الوسط   
                            beforcur.next = cur.next;
                            if (cur == tail) {
                                tail = beforcur;
                            }
                            cur.next = null;
                            size--;
                            return true;
                        }
                    }
                    beforcur = cur;
                    cur = cur.next;
                }

            }
        }
        return false;
    }
    public boolean editBook(String isbn, String newTitle, String newAuthor, int newCopies) {
        if (isbn == null || newTitle == null || newAuthor == null || size == 0||newCopies<0) {
            return false;
        } else if (findBook(isbn) == null) {
            return false;
        } else {
            BookNode editedbook = findBook(isbn);
            deleteBook(editedbook.isbn);
            editedbook.author = newAuthor;
            editedbook.copies = newCopies;
            editedbook.title = newTitle;           
            return addBook(editedbook);
        }
    }
}
