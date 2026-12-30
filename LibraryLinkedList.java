package DataStructerProject;

public class LibraryLinkedList {

    int size;
    SectionNode head;
    SectionNode tail;
    BorrowingCartList cart;

    public LibraryLinkedList() {
        size = 0;
        head = null;
        tail = null;
        cart = new BorrowingCartList();
    }
    public boolean add(int sectionNumber, BookNode b) {
        if (sectionNumber < 0 || sectionNumber >= size) {//لحتى نعرف اذا القسم موجود في المكتبة او لا
            return false;
        }
        if (b == null || b.isbn == null || b.sectionNumber != sectionNumber) {
            return false;
        }
        SectionNode cur = head;
        while (cur != null) {//بنفحص اذا الكتاب يلي اله نفس ال isban موجود في اي سكشن بنرجع فولس وما بنضيفه
            if (cur.books.findBook(b.isbn) != null) {
                return false;
            } else {
                cur = cur.next;
            }
        }
        if (cur == null) {     //يعني وصلنا اخر سكشن وما فيه كتاب له نفس ال isban
            cur = head;
            for (int i = 0; i < b.sectionNumber; i++) {                  //فبنضيف الكتاب في السكشن المطلوب 
                cur = cur.next;
            }

            return cur.books.addBook(b);
        }
        return false;
    }

    public boolean deleteBook(int sectionNumber, String isbn) {
        if (isbn == null || sectionNumber < 0 || sectionNumber >= size) {
            return false;
        }
        SectionNode cur = head;
        for (int i = 0; i < sectionNumber; i++) {                  //بنوصل للسكشن يلي معطينا اياه  
            cur = cur.next;
        }
        //اذا الكتاب موجود في السكشن افحص اذا موجود في السلة او لا وبناء عليه اما بنحذف واما ما بنحذف
        if (cart.findBook(isbn) != null) {
            return false;
        } else {
            return cur.books.deleteBook(isbn);
        }

    }
    public boolean editBook(int sectionNumber, String isbn, String newTitle, String newAuthor, int newCopies) {
        if (sectionNumber < 0 || sectionNumber >= size) {
            return false;
        }
        SectionNode cur = head;
        for (int i = 0; i < sectionNumber; i++) {                  //بنوصل للسكشن يلي معطينا اياه  
            cur = cur.next;
        }
        if (cart.findBook(isbn) != null) {
            return false;
        } else {
            return cur.books.editBook(isbn, newTitle, newAuthor, newCopies);
        }

    }

    public BookNode searchBook(String title, String isbn) {
        if (title == null || isbn == null) {
            System.out.println("not found ");
            return null;
        }
        BookNode searchedBook = null;
        SectionNode cur = head;
        while (cur != null) {
            if (cur.books.findBook(isbn) != null && cur.books.findBook(isbn).title.equals(title)) {
                searchedBook = cur.books.findBook(isbn);
                System.out.println("the section number of the searchedBook : " + searchedBook.sectionNumber + " And the copies = " + searchedBook.copies);
                return searchedBook;
            }
            cur = cur.next;
        }
        System.out.println("not found ");
        return null;
    }

    public boolean addToCart(String isbn) {
        if (isbn == null || cart.size == cart.MAX) {
            return false;
        }
        SectionNode cur = head;
        while (cur != null) {
            BookNode temp = cur.books.findBook(isbn);
            if (temp != null) {//اذا لقيت الكتاب
                if (temp.copies > 0) {
                    if (cart.addBook(temp)) {
                        temp.copies--;
                        return true;
                    }
                    return false;
                }
            }
            cur = cur.next;
        }
        return false;
    }

    public boolean returnFromCart(String isbn) {
        if (isbn == null || cart.size == 0) {
            return false;
        }
        if (cart.findBook(isbn) != null) {//اذا لقي الكتاب في السلة
            SectionNode cur = head;
            int secnomber = cart.findBook(isbn).sectionNumber;
            for (int i = 0; i < secnomber; i++) {
                cur = cur.next;
            }
            if (cur.books.findBook(isbn) != null) {
                if (cart.returnBook(isbn) != null) {
                    cur.books.findBook(isbn).copies++;
                    return true;
                }
                return false;
            }
        }
        return false;
    }
    public boolean confirmBorrowing() {
        if (cart.size==0) {
            return false;
        }
        BookNode cur=cart.head;
        System.out.println("The number of Borrowed books= "+cart.size);
        for (int i = 0; i < cart.size; i++) {
            System.out.println(cur);
            cur=cur.next;
        }
        cart.size=0;
        cart=new BorrowingCartList();
        return true;
    }

    public boolean addSection(String name) {

    if (name == null || name.trim().isEmpty()) {
        return false;
    }

    SectionNode newSection = new SectionNode(name);

    if (head == null) {
        head = newSection;
        tail = newSection;
    } else {
        tail.next = newSection;
        tail = newSection;
    }

    size++;
    return true;
}
}
