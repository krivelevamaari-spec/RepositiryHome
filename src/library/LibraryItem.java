package library;

public abstract class LibraryItem {

    protected Book book;
    protected BookStatus status;
    protected String libraryCode;
    protected double koef;
    public static final double BASE_RENTAL_COST = 50.0;

    public LibraryItem(Book book, String libraryCode) {
        this.book = book;
        this.libraryCode = libraryCode;
        this.status = BookStatus.AVAILABLE;
    }

    public abstract void setStatus(BookStatus status);

    public abstract String getInfo();

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public BookStatus getStatus() {
        return status;
    }

    public String getLibraryCode() {
        return libraryCode;
    }

    public void setLibraryCode(String libraryCode) {
        this.libraryCode = libraryCode;
    }

    public double calculateRentalFee(){
           double koef = 0.0;
           switch (status){
               case AVAILABLE:
                   koef = 0.0;
                   break;
               case BORROWED:
                   koef = 1.0;
                   break;
               case RESERVED:
                   koef = 0.5;
                   break;
           }
          return BASE_RENTAL_COST * koef;
    }

    @Override
    public String toString() {
        return "LibraryItem{" +
                "book=" + book +
                ", status=" + status +
                ", libraryCode='" + libraryCode + '\'' +
                '}';
    }
}
