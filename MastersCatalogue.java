package dsaProject1;

public class MastersCatalogue {
	public String isbn;
	public String bookId;
	public String title;
	public String author;
	public String subject;
	public boolean isIssued;
	public String issuedToMemberId;
	
	public MastersCatalogue(String isbn, String bookId, String title, String author, String subject, boolean isIssued, String issuedToMemberId)
	{
		 this.isbn = isbn;
	     this.bookId = bookId;
	     this.title = title;
	     this.author = author;
	     this.subject = subject;
	     this.isIssued = isIssued;
	     this.issuedToMemberId = issuedToMemberId;
	     
	}
	
	public String toString()
	{
		return isbn+"," + bookId+"," + title + "," + author + "," + subject + "," + isIssued + ","+ (issuedToMemberId == null ? "null" : issuedToMemberId) ;
	}

}
