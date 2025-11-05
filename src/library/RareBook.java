package library;

public class RareBook extends LibraryItem{
    public RareBook(Book book, String libraryCode) {
        super(book, libraryCode);
    }

    private Integer condition;

    public RareBook(Book book, String libraryCode, Integer condition) {
        super(book, libraryCode);
        this.condition = condition;
    }

    @Override
    public void setStatus(BookStatus status) {
            this.status = status;
        }

    @Override
    public String getInfo() {
        return "RegularBook - LibraryCode: " + libraryCode
                + ", Book info: [" + book.toString() + "]"
                + ", Status: " + status
                + ", Rental fee: " + calculateRentalFee();
    }

}

