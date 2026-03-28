package dsaProject1;

class BookHashTable {
    private MastersCatalogue[] table;
    private int size;

    BookHashTable(int capacity) {  
    	size = capacity;
        table = new MastersCatalogue[capacity];
    }

    // hash function: sum of char % size
    private int hash(String key) {
        int h = 0;
        for (int i = 0; i < key.length(); i++) {
            h += key.charAt(i);
        }
        return h % size;
    }

    // Insert book
    void put(MastersCatalogue book) {
        int idx = hash(book.bookId);
        // Linear probing if collision
        while (table[idx] != null && !table[idx].bookId.equals(book.bookId)) {
            idx = (idx + 1) % size;
        }
        table[idx] = book;
    }

    // Retrieve book
    MastersCatalogue get(String bookId) {
        int idx = hash(bookId);
        int start = idx;
        while (table[idx] != null) {
            if (table[idx].bookId.equals(bookId)) {
                return table[idx];
            }
            idx = (idx + 1) % size;
            if (idx == start)
            	{
            	 break; // full loop
            	}
        }
        return null;
    }
}
