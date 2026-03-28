package dsaProject1;

public class Member {
	private static int idCounter = 1000;
    private String memberId;
    private String name;
    private String contact;

    public Member(String name, String contact) {
        this.memberId = "M" + (++idCounter);
        this.name = name;
        this.contact = contact;
    }

    public String getMemberId() {
        return memberId; //for issuing book method
    }
    
    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }
    
    public String toString() {
        return memberId + "," + name + "," + contact;
    }
}
