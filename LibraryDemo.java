package dsaProject1;
import java.io.*;
import java.util.*;

public class LibraryDemo {
		// TODO Auto-generated method stub
		static Scanner sc= new Scanner(System.in);
		static MastersCatalogue books[]=new MastersCatalogue[200];
		static Member members[]= new Member[200];
		static long issuedDates[] = new long[200];
	    static int bookCount = 0;
	    static int memberCount = 0;
	    static FineList fineList = new FineList();
	    static final int Maxdays = 14;
	    static final int fineperday = 5;
	    
	    static RequestQueue requestQueue = new RequestQueue();
	    static BookHashTable bookTable=new BookHashTable(200);
	    static Stacks inputStack = new Stacks(10);
	    

	    
	    public static void main(String[] args) {
	    	loadBooks();
	        loadMembers();
	        loadQueue();
	        
//	        loadIssuedDates();
//	        loadFines();      
	        
	        while (true) {
	            System.out.println("\n===== 📚 Library Menu =====");
	            System.out.println(" ✨ Choose operation type: ");
	            System.out.println("M - 👤 Member related operations");
	            System.out.println("B - 📘📔Book related operations");
	            System.out.println("X - ❌ Exit");
	            System.out.print("Enter choice: ");

	            String choice = sc.nextLine().toUpperCase();

	            switch (choice) {
	                case "M":
	                    showMemberMenu();
	                    break;
	                case "B":
	                    showBookMenu();
	                    break;
	                case "X":
	                    saveBooks();
	                    saveMembers();
	                    saveQueue();
	                    System.out.println("Exiting... Data saved in file. 🎉");
	                    return;
	                default:
	                    System.out.println("Invalid choice. 🙁");
	            }
	        }
	        
	        

	        }
	    
	    static void showMemberMenu() {
	        System.out.println("\n===== 👥 Member Menu =====");
	        System.out.println("1. Register Member ➕");
	        System.out.println("2. Show All Members 📋");
	        System.out.println("3. Search Member 🔍");
	        System.out.println("4. Delete a Member 🗑️");
	        System.out.print("Enter choice: ");
	        int n = sc.nextInt();
	        sc.nextLine();

	        switch (n) {
	            case 1:
	                registerMember();
	                break;
	            case 2:
	                showAllMembers();
	                break;
	            case 3:
	            	searchMember();
	            	break;
	            case 4:
	            	deleteMember();
	            	break;
	            default:
	                System.out.println("Invalid choice. 🙁");
	        }
	    }
	    
	    static void showBookMenu() {
	        System.out.println("\n===== 📖 Book Menu =====");
	        System.out.println("1. Add Book ➕");
	        System.out.println("2. Issue Book 📤");
	        System.out.println("3. Return Book 📥");
	        System.out.println("4. Search Book 🔎");
	        System.out.println("5. Show All Books 📚");
	        System.out.println("6. Show Fines 💰");
	        System.out.println("7. Show Book Request Queue 🕒");
	        System.out.print("Enter choice: ");
	        int n = sc.nextInt();
	        sc.nextLine();

	        switch (n) {
	            case 1:
	                addBook();
	                break;
	            case 2:
	                issueBook();
	                break;
	            case 3:
	                returnBook();
	                break;
	            case 4:
	                searchBook();
	                break;
	            case 5:
	                showAllBooks();
	                break;
	            case 6:
	                fineList.displayFines();
	                break;
	            case 7:
	                showQueue();
	                break;


	            	
	            default:
	                System.out.println("Invalid choice. 🙁");
	        }
	    }
	    
	    static void showQueue() {
	        if (requestQueue.isEmpty()) {
	            System.out.println("📭 No pending requests in the queue.");
	            return;
	        }
	        System.out.println("===== 📚 Book Request Queue =====");
	        requestQueue.displayQueue();
	    }

	    
	    static void showAllMembers() {
	        if (memberCount == 0) {
	            System.out.println("No members 👥 registered.");
	            return;
	        }
	        System.out.println("===== 👥 All Registered Members =====");
	        for (int i = 0; i < memberCount; i++) {
	            Member m = members[i];
	            if(m!=null)
	            System.out.println((i + 1) + ". 🆔 ID: " + m.getMemberId() + " | 👤 Name: " + m.getName() + " | 📞 Contact: " + m.getContact());
	        }
	    }
	    
	    static void searchMember() {
	        System.out.println("Enter 1 or 2 to search using: 1. Member ID 🆔 \n2. Phone Number 📞");
	        int idChoice = sc.nextInt();
	        sc.nextLine();

	        String memberId = null;
	        if (idChoice == 1) {
	            System.out.print("Enter Member ID 🆔: ");
	            memberId = sc.nextLine();
	        } else if (idChoice == 2) {
	            System.out.print("Enter Phone Number 📞 : ");
	            String phone = sc.nextLine();
	            memberId = searchMemberByPhone(phone); 
	        }

	        int validMember = binarySearch(memberId);
	     
	        if (validMember != -1 && members[validMember] != null) {
	            Member m = members[validMember];
	           System.out.println("");
	            System.out.println("Found: 🆔 ID= " + m.getMemberId() + ", 👤 Name = " + m.getName() + ", 📞 Contact = " + m.getContact());
	        } else {
	            System.out.println("Member not found. 🙁");
	            
	        }
	    }
	    
	    static void deleteMember()
	    {
	    	System.out.println("1.Through member 🆔 to delete");
	    	System.out.println("2.Through mobile number 📞 to delete ");
	        int choice =sc.nextInt();
	                    sc.nextLine();
	    	switch(choice)
	    	{
	    	case 1:
	    		memb();
	    		break;
	    		
	    	case 2:
	    		mob();
	    		break;
	    		
	    	default:
	    		System.out.println("Invalid choice. 🙁"); 
	    	}
	    }
	    
	    static void memb()
	    {
	    	System.out.print("Enter 👤 Member ID to delete 🗑️ : ");
	        String memberId = sc.nextLine();
	        
	        int index = binarySearch(memberId);
	        
	        if (index != -1) {
	            // Shift members array to remove the member at index
	            for (int i = index; i < memberCount-1; i++) {
	                members[i] = members[i + 1];
	            }
	            members[--memberCount] = null;
	            System.out.println(" 👤 Member with ID " + memberId + " deleted 🗑️ successfully. 🎉");
	        } else {
	            System.out.println(" 👤 Member not found.");
	        }
	    }
	    
	    static void mob()
	    {
	    	System.out.print("Enter 📞 mobile number to delete 🗑️ member:");
	    	String mob=sc.nextLine();
	    	int index=0;
	    	
	    	for(int i=0;i<memberCount;i++)
	    	{
	    		if (members[i].getContact().equalsIgnoreCase(mob)) {
	                index = i;
	                break;
	            }
	    	}
	    	
	    	if (index != -1) {
	          
	            for (int i = index; i < memberCount - 1; i++) {
	                members[i] = members[i + 1];
	            }
	            members[--memberCount] = null;
	            System.out.println("👤 Member with 📞 contact " + mob + " deleted 🗑️ successfully. 🎉");
	        } else {
	            System.out.println(" 👤 Member not found.");
	        }
	    }

	    
	    static void showAllBooks() {
	        if (bookCount == 0) {
	            System.out.println("No books 📘 in the library.");
	            return;
	        }
	        System.out.println("===== 📖 All Books in Library =====");
	        for (int i = 0; i < bookCount; i++) {
	            MastersCatalogue b = books[i];
	            System.out.println((i + 1) + ". 🆔" + b.bookId + " - " + b.title + " by " + b.author + (b.isIssued ? " 🔒 [Issued]" : " ✅ [Available]"));
	        }
	    }
	    
	    
	    
	    static void registerMember() 
	    {
	    	 String name = null;
	    	 String contact = null;
	    	 
	    	 System.out.println("Enter 👤 Name: ");
    		 name = sc.nextLine();
    		 inputStack.push(name);
    		 System.out.println("Enter Contact Number 📞: ");
    	     contact = sc.nextLine();
    	     inputStack.push(contact);
	    	 
	    	 while (true) 
	    	 {
	    		
	    	     // Show entered details
	    	     System.out.println("\nYou entered:");
	    	     System.out.println("👤 Name: " + name);
	    	     System.out.println("📞 Contact: " + contact);
	    	     
	    	     System.out.println("\nConfirm registration? \nEnter 1 to go back, 2 to confirm, 0 to cancel:");
	    	     
	    	     int choice = sc.nextInt();
	    	     sc.nextLine();
	    	     
	      if (choice == 2) 
	     {
	    	        // Confirm registration
	    	 members[memberCount++] = new Member(name, contact);
        	 System.out.println("👤 Member registered with 🆔 ID: " + members[memberCount - 1].getMemberId());
	         inputStack.clear();
	         return;
	      }
	      else if (choice == 1) 
	      {
	    	    	 
	    	            // Go back one step
	          if (!inputStack.isEmpty()) 
	          {
	    	        	 
	              String last = inputStack.pop(); // remove last input
	                    if (last.equals(contact)) {
	    	                System.out.print("Re-enter Contact Number 📞 : ");
	    	                contact = sc.nextLine();
	    	                
	    	                System.out.println("Enter 1 to re-enter 👤 name, any other number to continue: ");
	    	                int ch=sc.nextInt();
	    	                sc.nextLine();
	    	                if(ch==1)
	    	                {
	    	                	String na = inputStack.pop();
	    	                	if(na.equals(name))
	    	                	{
	    	                	System.out.print("Re-enter 👤 name: ");
	    	                	name=sc.nextLine();
	    	                	inputStack.push(name);
	    	                	}
	    	                }
	    	                inputStack.push(contact);
	    	            }  
	                    
	                    
	    	        }
	    	    } else if (choice == 0) {
	    	        System.out.println("❌ Registration cancelled.");
	    	        inputStack.clear();
	    	        return;
	    	    }
	    	    else {
	    	        System.out.println("Invalid choice. Try again.");
	    	    }
	    	}
	    }
	  
	    
	    
	    
	    static void addBook() {
	    	while(true)
	    	{
	        System.out.print("Enter 📖 ISBN: ");
	        String isbn = sc.nextLine();
	        
	        //counting the number of books already available under the isbn entered
	        int copy=0;
	        for(int i=0;i<bookCount;i++)
	        {
	        	if(books[i].isbn.equalsIgnoreCase(isbn))
	        	{
	        		copy++;
	        	}
	        }
	        String bookId = isbn+"-"+(copy+1);
	        
	        System.out.print("Enter Title: ");
	        String title = sc.nextLine();
	        System.out.print("Enter Author: ");
	        String author = sc.nextLine();
	        System.out.print("Enter 📖 Subject: ");
	        String subject = sc.nextLine();
	        MastersCatalogue t = new MastersCatalogue(isbn, bookId, title, author, subject, false, null);
	        books[bookCount++] = t;
	        bookTable.put(t);
	        System.out.println("📖 Book added successfully. 🎉");
	        System.out.print("\nWant to add another book, enter 1 to add new 📖 book:");
	        int ch=sc.nextInt();
	              sc.nextLine();
	        if(ch==1)
	        {
	        	continue;
	        }
	        else
	        {
	        	
	        	sortBooks();
	        	return;
	        }
	    	}
	    }
	    
	    static void sortBooks() {
	        if (bookCount > 1) {
	            mergeSort(books, 0, bookCount - 1);
	        }
	    }

	    static void mergeSort(MastersCatalogue[] arr, int left, int right) {
	        if (left < right) {
	            int mid = (left + right) / 2;

	            // Sort left half
	            mergeSort(arr, left, mid);

	            // Sort right half
	            mergeSort(arr, mid + 1, right);

	            // Merge both halves
	            merge(arr, left, mid, right);
	        }
	    }

	    static void merge(MastersCatalogue[] arr, int left, int mid, int right) {
	        int n1 = mid - left + 1;
	        int n2 = right - mid;

	        MastersCatalogue[] L = new MastersCatalogue[n1];
	        MastersCatalogue[] R = new MastersCatalogue[n2];

	        // Copy data into temp arrays
	        for (int i = 0; i < n1; i++) {
	            L[i] = arr[left + i];
	        }
	        for (int j = 0; j < n2; j++) {
	            R[j] = arr[mid + 1 + j];
	        }

	        int i = 0, j = 0, k = left;

	        // Merge back into original array
	        while (i < n1 && j < n2) {
	            int cmp = L[i].isbn.compareToIgnoreCase(R[j].isbn);

	            if (cmp < 0 || (cmp == 0 && L[i].bookId.compareToIgnoreCase(R[j].bookId) <= 0)) {
	                arr[k] = L[i];
	                i++;
	            } else {
	                arr[k] = R[j];
	                j++;
	            }
	            k++;
	        }

	        // Copy remaining elements
	        while (i < n1) {
	            arr[k] = L[i];
	            i++;
	            k++;
	        }
	        while (j < n2) {
	            arr[k] = R[j];
	            j++;
	            k++;
	        }
	    }

	    
	    static void issueBook() {
	        // Ask for Member ID or Phone Number
	        System.out.println("Enter 1 or 2 to verify using: 1. 👤 Member ID  2. Phone Number 📞");
	        int idChoice = sc.nextInt();
	        sc.nextLine();

	        String memberId = null;
	        if (idChoice == 1) {
	            System.out.print("Enter 👤 Member ID: ");
	            memberId = sc.nextLine();
	        } else if (idChoice == 2) {
	            System.out.print("Enter Phone Number 📞: ");
	            String phone = sc.nextLine();
	            memberId = searchMemberByPhone(phone); // <-- implement this helper
	        }

	        int validMember = binarySearch(memberId);
	        if (validMember == -1) {
	            System.out.println(" ❌ Member not registered.");
	            return;
	        }

	        //  Search books
	        System.out.println("Search by: 1. Title  2. Subject");
	        int choice = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter keyword: ");
	        String keyword = sc.nextLine();

	        // Collect matches in a array
	        int matchingIndexes[] = new int[bookCount];
	        int matchCount = 0;

	        for (int i = 0; i < bookCount; i++) {
	            MastersCatalogue b = books[i];
	            if ((choice == 1 && b.title.equalsIgnoreCase(keyword)) ||
	                (choice == 2 && b.subject.equalsIgnoreCase(keyword))) {
	                matchingIndexes[matchCount++] = i;
	            }
	        }

	        if (matchCount == 0) {
	            System.out.println("No 📖 books found for keyword: " + keyword);
	            return;
	        }

	        // Show all matches
	        System.out.println("Matching 📖 books:");
	        for (int j = 0; j < matchCount; j++) {
	            MastersCatalogue b = books[matchingIndexes[j]];
	            System.out.println((j + 1) + ". " + b.title + " (ID: " + b.bookId + ") - " +
                                                 (b.isIssued ? "Issued to " + b.issuedToMemberId : " ✅ Available"));
	        }

	        // Ask user to choose
	        System.out.print("Enter the number of the 📖 book you want to issue: ");
	        int selection = sc.nextInt();
	        sc.nextLine();

	        if (selection < 1 || selection > matchCount) {
	            System.out.println("Invalid selection.");
	            return;
	        }
	        
            int index=matchingIndexes[selection - 1];
	        String chosenBookId = books[index].bookId;
	        MastersCatalogue chosenBook = bookTable.get(chosenBookId);
	        
	        if (chosenBook == null) {
	            System.out.println("❌ Error:  📖 Book not found in hash table.");
	            return;
	        }

	        // Isuue 
	        if (chosenBook.isIssued) {
	            System.out.println("  📖 Book already 🔒 issued. Adding request to queue.");
	            requestQueue.enqueue(memberId, chosenBook.bookId);
	        } else {
	            chosenBook.isIssued = true;
	            chosenBook.issuedToMemberId = memberId;
	            issuedDates[findBookIndex(chosenBook.bookId)] = System.currentTimeMillis();
	            System.out.println("📖 Book issued successfully to 👤  member " + memberId +  "🎉	. Due in " + Maxdays + " days ⏳.");
	        }
	    }
	    
	    static String searchMemberByPhone(String phone) {
	        for (int i = 0; i < memberCount; i++) {
	            if (members[i].getContact().equalsIgnoreCase(phone)) {
	                return members[i].getMemberId();
	            }
	        }
	        return null; // not found
	    }

	    static int binarySearch(String memberId)
	    {
	    	int si=0;
	    	int ei=memberCount-1;
	    	while (si<=ei)
	    	{
	    		int mi=(si+ei)/2;
	    		int mitf=members[mi].getMemberId().compareToIgnoreCase(memberId);
	    		if(mitf==0)
	    		{
	    			return mi;
	    		}
	    		else if (mitf<0)
	    		{
	    			si=mi+1;
	    		}
	    		else
	    		{
	    			ei=mi-1;
	    		}
	    	}
	    	return -1; 
	    }
	    
	    
	    
	    static void returnBook() {
	        System.out.println("Enter 👤 Member ID: ");
	        String memberId = sc.nextLine();
	        System.out.print("Enter 📖 Book ID: ");
	        String bookId = sc.nextLine();

	        MastersCatalogue b = bookTable.get(bookId);  // manual hash lookup

	        if (b == null || !b.isIssued) {
	            System.out.println("📖 Book not found or not issued.");
	            return;
	        }

	        if (!b.issuedToMemberId.equals(memberId)) {
	            System.out.println("This 📖 book was not issued to 👤 Member ID: " + memberId);
	            return;
	        }

	        // Mark as returned
	        b.isIssued = false;
	        b.issuedToMemberId = null;

	        long issueTime = issuedDates[findBookIndex(bookId)];
	        issuedDates[findBookIndex(bookId)] = 0;

	        // Fine calculation
	        long days = (System.currentTimeMillis() - issueTime) / (1000 * 60 * 60 * 24);
	        if (days > Maxdays) {
	            int fine = (int) (days - Maxdays) * fineperday;
	            System.out.println("📖 Book returned. 💰 Fine: " + fine + " Rupees.");
	            fineList.addFine(b.bookId, memberId, fine);
	        } else {
	            System.out.println("📖 Book returned. No fine.");
	        }
	        
	        saveIssuedRecords();

	        // Queue notification
	        if (!requestQueue.isEmpty()) {
	            boolean notifiedNext = false;
	            int queueSize = 0;

	            while (!requestQueue.isEmpty() && !notifiedNext && queueSize < 200) {
	                RequestNodeQueues nextRequest = requestQueue.dequeue();
	                queueSize++;

	                if (nextRequest.bookId.equals(b.bookId)) {
	                    System.out.println("📖Book is available. 👤 Member ID: " + nextRequest.memberId + " can be informed 🔔.");
	                    notifiedNext = true;
	                } else {
	                    requestQueue.enqueue(nextRequest.memberId, nextRequest.bookId);
	                }
	            }
	        }
	    }
	    
	    static int findBookIndex(String bookId) {
	        for (int i = 0; i < bookCount; i++) {
	            if (books[i] != null && books[i].bookId.equalsIgnoreCase(bookId)) {
	                return i;  // return the position where the book is stored
	            }
	        }
	        return -1;  // not found
	    }


	    
	    static void searchBook() {
	        System.out.println(" 🔎 Search by: 1. Title  2. Subject");
	        int choice = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter keyword: ");
	        String keyword = sc.nextLine();

	        boolean found = false;
	        for (int i = 0; i < bookCount; i++) 
	        {
	            MastersCatalogue b = books[i];
	            if ((choice == 1 && b.title.equalsIgnoreCase(keyword)) ||
	                (choice == 2 && b.subject.equalsIgnoreCase(keyword))) 
	            {
	                System.out.println("Found: " + b.bookId + " - " + b.title + " subject by " + b.author + (b.isIssued ? "🔒 [Issued]" : "✅ [Available]"));
	                found = true;
	            }
	        }
	        if (!found) 
	        {
	        	System.out.println("📖 Book not found.");
	        }
	    }
	    
	    
	  
	    static void loadBooks() {
	        try (FileReader fr = new FileReader("books1.txt");
	             Scanner fileScanner = new Scanner(fr)) 
	        {
	            while (fileScanner.hasNextLine()) {
	                String[] parts = fileScanner.nextLine().split(",");
	                MastersCatalogue b = new MastersCatalogue(parts[0], parts[1], parts[2], parts[3], parts[4], Boolean.parseBoolean(parts[5]), parts.length > 6 ? parts[6] : null);
	                books[bookCount++] = b;
	                bookTable.put(b);
	            }
	        } catch (Exception e) {
	            System.out.println("No books file found.");
	        }
	    }

	    static void saveBooks() {
	        try (FileWriter fw = new FileWriter("books1.txt")) 
	        {
	            for (int i = 0; i < bookCount; i++) {
	                fw.write(books[i].toString() + "\n");
	            }
	        } catch (Exception e) {
	            System.out.println("Error saving books.");
	        }
	    }
	    
	    static void loadMembers() {
	        try (FileReader fr = new FileReader("members1.txt");
	             Scanner fileScanner = new Scanner(fr)) {
	            while (fileScanner.hasNextLine()) {
	                String[] parts = fileScanner.nextLine().split(",");
	                members[memberCount++] = new Member(parts[1], parts[2]); 
	                    // id is getting generated, so not storing in file
	            }
	        } catch (Exception e) {
	            System.out.println("No member file found.");
	        }
	    }
	    
	    static void saveMembers() {
	        try (FileWriter fw = new FileWriter("members1.txt")) {
	            for (int i = 0; i < memberCount; i++) {
	                fw.write(members[i].toString() + "\n");
	            }
	        } catch (Exception e) {
	            System.out.println("Error saving members.");
	        }
	    }
	    
	    
	    static void saveQueue() {
	        try (FileWriter fw = new FileWriter("queue.txt")) {
	            RequestNodeQueues temp = requestQueue.getFront();
	            while (temp != null) {
	                fw.write(temp.memberId + "," + temp.bookId + "\n");
	                temp = temp.link;
	            }
	        } catch (Exception e) {
	            System.out.println("⚠️ Error saving queue.");
	        }
	    }

	    static void loadQueue() {
	        try (FileReader fr = new FileReader("queue.txt");
	             Scanner fileScanner = new Scanner(fr)) {
	            while (fileScanner.hasNextLine()) {
	                String[] parts = fileScanner.nextLine().split(",");
	                requestQueue.enqueue(parts[0], parts[1]);
	            }
	        } catch (Exception e) {
	            System.out.println("📭 No queue file found.");
	        }
	    }
	    
	    
	    static void saveIssuedRecords() {
	        try (FileWriter fw = new FileWriter("issued.txt")) {
	            for (int i = 0; i < bookCount; i++) {
	                if (books[i].isIssued) {
	                    fw.write(books[i].bookId + "," +
	                             books[i].issuedToMemberId + "," +
	                             issuedDates[i] + "\n");
	                }
	            }
	        } catch (Exception e) {
	            System.out.println("⚠️ Error saving issued records.");
	        }
	    }
	    
	    static void loadIssuedRecords() {
	        try (FileReader fr = new FileReader("issued.txt");
	             Scanner fileScanner = new Scanner(fr)) {
	            while (fileScanner.hasNextLine()) {
	                String[] parts = fileScanner.nextLine().split(",");
	                String bookId = parts[0];
	                String memberId = parts[1];
	                long issueTime = Long.parseLong(parts[2]);

	                MastersCatalogue b = bookTable.get(bookId);
	                if (b != null) {
	                    b.isIssued = true;
	                    b.issuedToMemberId = memberId;
	                    issuedDates[findBookIndex(bookId)] = issueTime;
	                }
	            }
	        } catch (Exception e) {
	            System.out.println("📭 No issued records file found.");
	        }
	    }
	    
	    




}
