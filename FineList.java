package dsaProject1;

public class FineList 
{
	FineNode head;
	
	public void addFine(String bookId, String memberId, int fineAmount) 
	{
        FineNode t = new FineNode(bookId, memberId, fineAmount);
        if (head == null) {
            head = t;
        } else {
            FineNode temp = head;
            while (temp.next != null) { 
            temp = temp.next;
            temp.next = t;
            }
        }
    }
	
	public void displayFines() {
        if (head == null) 
        {
            System.out.println("No fines recorded.");
            return;
        }
        FineNode temp = head;
        System.out.println("===== Fine Records =====");
        while (temp != null) {
            System.out.println("BookID: " + temp.bookId + ", MemberID: " + temp.memberId + ", Fine: " + temp.fineAmount + " Rupees");
            temp = temp.next;
        }
    }
}
