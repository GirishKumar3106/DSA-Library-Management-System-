package dsaProject1;

public class FineNode 
{
	String bookId;
    String memberId;
    int fineAmount;
    FineNode next; //assuming SLL
    
    public FineNode(String bookId, String memberId, int fineAmount) 
    {
        this.bookId = bookId;
        this.memberId = memberId;
        this.fineAmount = fineAmount;
        this.next = null;
    }
    
    public String toString() {
        return bookId + "," + memberId + "," + fineAmount;
    }
}
