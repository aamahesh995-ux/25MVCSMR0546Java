package labprogram.bookdriver;

class Book {
    //Instance variables
    int bookId;
    String bookName;
    String author;
    double price;

    // 1. Default constructor
    Book(){
        bookId = 101;
        bookName = "unknown";
        author = "unknown";
        price = 0.0;
    }
    //2.Parameterized constructor (4 parameters)
    Book(int bookId,String bookName, String author, double price){
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;

    }

    //3.Overloaded constructor (2 parameters)
    Book(int bookId, String bookName){
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = "not assigned";
        this.price = 0.0;
    }

    //4. Overloaded constructor (3 parameters)
    Book(int bookId , String bookName , String author){
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    //Display method
    void display(){
        System.out.println("Book ID : " + bookId);
        System.out.println("Book Name : "+ bookName);
        System.out.println("Auther :"+ author);
        System.out.println("price :"+ price);
        System.out.println("---------------------------");
    }
}
