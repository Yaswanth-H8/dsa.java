import java.util.ArrayList; // CO4: Using Java Collections Framework (List) for efficient data storage
import java.util.Scanner;   // Used for user input handling

public class dsa {
    
    static ArrayList<String> members = new ArrayList<String>(); // CO2, CO4: List ADT implementation using ArrayList (dynamic array)
    static ArrayList<String> classes = new ArrayList<String>(); // CO2: Storing class records using linear data structure
    static ArrayList<String> trainers = new ArrayList<String>(); // CO5: Practical application of linear data structures
    
    static Scanner input = new Scanner(System.in); // Input utility
    
      public static void main(String[] args) {
        
        addSampleData(); // CO5: Real-world application data initialization
        
        System.out.println("=========================================");
        System.out.println("   FITLIFE GYM MANAGEMENT SYSTEM"); // CO6: Application development using DS
        System.out.println("=========================================");
        
        while (true) { // Loop for continuous menu-driven execution (application workflow)
            System.out.println("\n======== MAIN MENU ========");
            System.out.println("1. Manage Members");
            System.out.println("2. Manage Classes");
            System.out.println("3. Manage Trainers");
            System.out.println("4. Search");
            System.out.println("5. View Statistics");
            System.out.println("6. Show All Data");
            System.out.println("7. Exit");
            System.out.println("===========================");
            System.out.print("Your Choice: ");
            
            int choice = input.nextInt(); // Reading user input
            input.nextLine();
            
            if (choice == 1) {
                manageMembers(); // CO5: Application functionality using data structures
            } else if (choice == 2) {
                manageClasses(); // Managing class schedule data
            } else if (choice == 3) {
                manageTrainers(); // Managing trainer information
            } else if (choice == 4) {
                searchMenu(); // CO1: Searching algorithm implementation
            } else if (choice == 5) {
                viewStatistics(); // Data analysis using traversal
            } else if (choice == 6) {
                showAll(); // Traversal of multiple lists
            } else if (choice == 7) {
                System.out.println("\n=========================================");
                System.out.println("  Thank you for using FITLIFE GYM!");
                System.out.println("  Stay Fit, Stay Healthy! 💪");
                System.out.println("=========================================");
                break; // Exit condition
            } else {
                System.out.println("❌ Invalid choice!");
            }
        }
    }
    
    // ============ MEMBER MANAGEMENT ============
    public static void manageMembers() {
        System.out.println("\n==== MEMBER MANAGEMENT ====");
        System.out.println("1. Add Member");
        System.out.println("2. Remove Member");
        System.out.println("3. View All Members");
        System.out.print("Choice: ");
        
        int choice = input.nextInt();
        input.nextLine();
        
        if (choice == 1) {
            System.out.println("\n--- Add New Member ---");
            System.out.print("Name: ");
            String name = input.nextLine();
            System.out.print("Age: ");
            String age = input.nextLine();
            System.out.print("Phone: ");
            String phone = input.nextLine();
            System.out.print("Membership (Basic/Premium/VIP): ");
            String type = input.nextLine();
            
            members.add(name + "|" + age + "|" + phone + "|" + type); // CO2: Insert operation in ADT (List)
            System.out.println("✅ Member added successfully!");
            
        } else if (choice == 2) {
            viewMembers();
            if (!members.isEmpty()) { // Checking list condition
                System.out.print("\nEnter member number to remove: ");
                int num = input.nextInt();
                input.nextLine();
                
                if (num > 0 && num <= members.size()) {
                    members.remove(num - 1); // CO2: Delete operation in ADT
                    System.out.println("✅ Member removed!");
                } else {
                    System.out.println("❌ Invalid number!");
                }
            }
        } else if (choice == 3) {
            viewMembers(); // CO2: Traversal operation
        }
    }
    
    public static void viewMembers() {
        System.out.println("\n======== ALL MEMBERS ========");
        if (members.isEmpty()) {
            System.out.println("No members found.");
        } else {
            for (int i = 0; i < members.size(); i++) { // CO2: Traversing linear data structure
                String[] data = members.get(i).split("\\|"); // Accessing stored data
                System.out.println("\n" + (i + 1) + ". " + data[0]);
                System.out.println("   Age: " + data[1] + " | Phone: " + data[2]);
                System.out.println("   Type: " + data[3]);
            }
        }
        System.out.println("\nTotal: " + members.size() + " members"); // Using size() method of List
    }
    
    // ============ CLASS MANAGEMENT ============
    public static void manageClasses() {
        System.out.println("\n==== CLASS MANAGEMENT ====");
        System.out.println("1. Add Class");
        System.out.println("2. Remove Class");
        System.out.println("3. View All Classes");
        System.out.print("Choice: ");
        
        int choice = input.nextInt();
        input.nextLine();
        
        if (choice == 1) {
            System.out.println("\n--- Add New Class ---");
            System.out.print("Class Name: ");
            String name = input.nextLine();
            System.out.print("Time: ");
            String time = input.nextLine();
            System.out.print("Instructor: ");
            String instructor = input.nextLine();
            System.out.print("Day (Mon/Tue/Wed...): ");
            String day = input.nextLine();
            System.out.print("Capacity: ");
            String capacity = input.nextLine();
            
            classes.add(name + "|" + time + "|" + instructor + "|" + day + "|" + capacity); // Insert operation
            System.out.println("✅ Class added successfully!");
            
        } else if (choice == 2) {
            viewClasses();
            if (!classes.isEmpty()) {
                System.out.print("\nEnter class number to remove: ");
                int num = input.nextInt();
                input.nextLine();
                
                if (num > 0 && num <= classes.size()) {
                    classes.remove(num - 1); // Delete operation
                    System.out.println("✅ Class removed!");
                } else {
                    System.out.println("❌ Invalid number!");
                }
            }
        } else if (choice == 3) {
            viewClasses(); // Traversal operation
        }
    }
    
    public static void viewClasses() {
        System.out.println("\n======== ALL CLASSES ========");
        if (classes.isEmpty()) {
            System.out.println("No classes found.");
        } else {
            for (int i = 0; i < classes.size(); i++) { // Traversing list
                String[] data = classes.get(i).split("\\|");
                System.out.println("\n" + (i + 1) + ". " + data[0]);
                System.out.println("   Time: " + data[1] + " | Day: " + data[3]);
                System.out.println("   Instructor: " + data[2]);
                System.out.println("   Capacity: " + data[4]);
            }
        }
        System.out.println("\nTotal: " + classes.size() + " classes");
    }
    
    // ============ TRAINER MANAGEMENT ============
    public static void manageTrainers() {
        System.out.println("\n==== TRAINER MANAGEMENT ====");
        System.out.println("1. Add Trainer");
        System.out.println("2. Remove Trainer");
        System.out.println("3. View All Trainers");
        System.out.print("Choice: ");
        
        int choice = input.nextInt();
        input.nextLine();
        
        if (choice == 1) {
            System.out.println("\n--- Add New Trainer ---");
            System.out.print("Name: ");
            String name = input.nextLine();
            System.out.print("Specialization: ");
            String spec = input.nextLine();
            System.out.print("Experience (years): ");
            String exp = input.nextLine();
            System.out.print("Phone: ");
            String phone = input.nextLine();
            
            trainers.add(name + "|" + spec + "|" + exp + "|" + phone); // Insert into list
            System.out.println("✅ Trainer added successfully!");
            
        } else if (choice == 2) {
            viewTrainers();
            if (!trainers.isEmpty()) {
                System.out.print("\nEnter trainer number to remove: ");
                int num = input.nextInt();
                input.nextLine();
                
                if (num > 0 && num <= trainers.size()) {
                    trainers.remove(num - 1); // Delete operation
                    System.out.println("✅ Trainer removed!");
                } else {
                    System.out.println("❌ Invalid number!");
                }
            }
        } else if (choice == 3) {
            viewTrainers(); // Traversal
        }
    }
    
    public static void viewTrainers() {
        System.out.println("\n======== ALL TRAINERS ========");
        if (trainers.isEmpty()) {
            System.out.println("No trainers found.");
        } else {
            for (int i = 0; i < trainers.size(); i++) { // Traversal of list
                String[] data = trainers.get(i).split("\\|");
                System.out.println("\n" + (i + 1) + ". " + data[0]);
                System.out.println("   Specialization: " + data[1]);
                System.out.println("   Experience: " + data[2] + " years");
                System.out.println("   Phone: " + data[3]);
            }
        }
        System.out.println("\nTotal: " + trainers.size() + " trainers");
    }
    
    // ============ SEARCH ============
    public static void searchMenu() {
        System.out.println("\n==== SEARCH ====");
        System.out.println("1. Search Member");
        System.out.println("2. Search Class");
        System.out.print("Choice: ");
        
        int choice = input.nextInt();
        input.nextLine();
        
        if (choice == 1) {
            System.out.print("Enter member name: ");
            String search = input.nextLine().toLowerCase();
            boolean found = false;
            
            for (String member : members) { // CO1: Linear Search algorithm
                String[] data = member.split("\\|");
                if (data[0].toLowerCase().contains(search)) { // Searching condition
                    System.out.println("\n✅ Found: " + data[0]);
                    System.out.println("   Age: " + data[1] + " | Phone: " + data[2]);
                    System.out.println("   Type: " + data[3]);
                    found = true;
                }
            }
            if (!found) System.out.println("❌ No member found!");
            
        } else if (choice == 2) {
            System.out.print("Enter class name: ");
            String search = input.nextLine().toLowerCase();
            boolean found = false;
            
            for (String cls : classes) { // Linear search on class list
                String[] data = cls.split("\\|");
                if (data[0].toLowerCase().contains(search)) {
                    System.out.println("\n✅ Found: " + data[0]);
                    System.out.println("   Time: " + data[1] + " | Day: " + data[3]);
                    System.out.println("   Instructor: " + data[2]);
                    found = true;
                }
            }
            if (!found) System.out.println("❌ No class found!");
        }
    }
    
    // ============ STATISTICS ============
    public static void viewStatistics() {
        System.out.println("\n======== GYM STATISTICS ========");
        System.out.println("📊 Total Members: " + members.size()); // Using size() to calculate statistics
        System.out.println("📊 Total Classes: " + classes.size());
        System.out.println("📊 Total Trainers: " + trainers.size());
        
        int basic = 0, premium = 0, vip = 0;
        for (String member : members) { // Traversal for data analysis
            String type = member.split("\\|")[3].toLowerCase();
            if (type.contains("basic")) basic++;
            else if (type.contains("premium")) premium++;
            else if (type.contains("vip")) vip++;
        }
        
        System.out.println("\n--- Membership Types ---");
        System.out.println("Basic: " + basic);
        System.out.println("Premium: " + premium);
        System.out.println("VIP: " + vip);
        System.out.println("================================");
    }
    
    // ============ SHOW ALL ============
    public static void showAll() {
        System.out.println("\n=========================================");
        System.out.println("         COMPLETE GYM DATA");
        System.out.println("=========================================");
        viewMembers(); // Traversal
        System.out.println("\n---------");
        viewClasses(); // Traversal
        System.out.println("\n---------");
        viewTrainers(); // Traversal
    }
    
    // ============ SAMPLE DATA ============
    public static void addSampleData() {
        members.add("John Smith|28|9876543210|Premium"); // Preloaded dataset
        members.add("Sarah Johnson|25|9876543211|VIP");
        members.add("Mike Brown|30|9876543212|Basic");
        
        classes.add("Yoga|6:00 AM|Emily Wilson|Mon|20");
        classes.add("CrossFit|7:00 AM|David Lee|Wed|15");
        
        trainers.add("Emily Wilson|Yoga|8|9998887770");
        trainers.add("David Lee|Strength|5|9998887771");
    }
}