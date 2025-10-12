package library;

public class RegularBook extends LibraryItem{
    public RegularBook(Book book, String libraryCode) {
        super(book, libraryCode);
    }

    @Override
    public void setStatus(BookStatus status) {
           if(status == BookStatus.RESERVED){
               System.out.println("Обычные книги не резервируют");
               this.status = BookStatus.AVAILABLE;
           }else {
               this.status = status;
           }
    }

    @Override
    public String getInfo() {
        return "RegularBook - LibraryCode: " + libraryCode
                + ", Book info: [" + book.toString() + "]"
                + ", Status: " + status
                + ", Rental fee: " + calculateRentalFee();
    }
}
