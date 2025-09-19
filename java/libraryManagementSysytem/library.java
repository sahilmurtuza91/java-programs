package libraryManagementSysytem;
import java.util.Scanner;

class mylibrary{
	String []availableBooks= new String[100];
	String[] issuedBook=new String[100];
	int availablebookCount=0;
	int issuebookCount=0;
	Scanner s=new Scanner(System.in);
	
	void addBooks(String bookname) {
//		System.out.println("Enter the book name to add to library");
//		String bookname=s.nextLine();
		boolean t=true;
		for(int i=0; i<availablebookCount; i++) {
			if(availableBooks[i]==null) {
				availableBooks[i]=bookname;
				System.out.println("'"+bookname+"' has been added to the Library");
				t=false;
				break;
			}
		}
		if(t) {
			availableBooks[availablebookCount]=bookname;
			availablebookCount++;
			System.out.println("'"+bookname+"' has been added to the Library");
		}
			
	}
	
	void issueBook() {
	    System.out.println("Enter the book name that you want to issue from the library:");
	    String issuebook = s.nextLine();
	    boolean foundInLibrary = false;
	    boolean issued = false;

	    // Step 1: Search for the book in availableBooks
	    for (int i = 0; i < availablebookCount; i++) {
	        if (availableBooks[i] != null && availableBooks[i].equalsIgnoreCase(issuebook)) {
	            foundInLibrary = true;

	            // Step 1: Try to reuse a null slot in issuedBook[]
	            for (int p = 0; p < issuedBook.length; p++) {
	                if (issuedBook[p] == null) {
	                    issuedBook[p] = availableBooks[i];
	                    availableBooks[i] = null;
	                    issued = true;
	                    System.out.println("Your issued book is '" + issuebook + "'");
	                    break;
	                }
	            }

	            // Step 2: If no null slot, put at next available index
	            if (!issued) {
	               
	                	if (issuebookCount > issuedBook.length) {
		                    issuedBook[issuebookCount] = availableBooks[i];
		                    issuebookCount++;
		                    availableBooks[i] = null;
		                    issued = true;
		                    System.out.println("Your issued book is '" + issuebook + "'");
		                } else {
		                    System.out.println("No space for more issued books!");
		                }
	                }
	            

	            break; // stop searching availableBooks
	        }
	    }

	    if (!foundInLibrary) {
	        System.out.println("Book is not available in the library.");
	    }
	}

	
	void returnBook() {
	    System.out.println("Enter the book name that you want to return");
	    String returnbook = s.nextLine();
	    boolean returned = false;

	    // Search through entire issuedBook array
	    for (int i = 0; i < issuedBook.length; i++) {
	        if (issuedBook[i] != null && issuedBook[i].equalsIgnoreCase(returnbook)) {
	            issuedBook[i] = null; // free the slot first
	            addBooks(returnbook); // now safely add back to availableBooks
	            returned = true;
	            System.out.println("'" + returnbook + "' is returned to the library");
	            break;
	        }
	    }

	    if (!returned) {
	        System.out.println("This book was not issued by you!...");
	    }
	}

	
	void availableBook() {
		System.out.println("Showing the available Books in the lirary....");
		System.out.println("-----------------------------");
		for(int i=0; i<availablebookCount; i++) {
			if(availableBooks[i]== null) {
				continue;
			}
			System.out.println("-"+availableBooks[i]);
		}System.out.println("-----------------------------");
	}
}
public class library {
public static void main(String[] args) {
	System.out.println("--------------------:LIBRARY MANAGEMENT SYSTEM:--------------------");
	mylibrary l=new mylibrary();
	Scanner sc=new Scanner(System.in);
	int choice;
	do {
        System.out.println("\n--- Library Menu ---");
        System.out.println("1. Add Book");
        System.out.println("2. Issue Book");
        System.out.println("3. Return Book");
        System.out.println("4. Show Available Books");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        sc.nextLine(); 
        
        switch(choice) {
        case 1: System.out.println("Enter the book name to add to the library:");
        		String book=sc.nextLine();
        		l.addBooks(book);
        		break;
        case 2: l.issueBook();
        		break;
        case 3: l.returnBook();
        		break;
        case 4: l.availableBook();
        		break;
        case 5: System.out.println("Exiting Library System. Goodbye!");
        		break;
        default: System.out.println("Invalid enter a valid choice");
        		
        }
	}while(choice!=5);
    sc.close();
}
}
