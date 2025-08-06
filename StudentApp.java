package StudentManagement;


	import java.util.Scanner;

	public class StudentApp {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        StudentService service = new StudentService();
	        int choice;

	        do {
	            System.out.println("\n--- Student Management System ---");
	            System.out.println("1. Add Student");
	            System.out.println("2. View Students");
	            System.out.println("3. Update Student");
	            System.out.println("4. Delete Student");
	            System.out.println("5. Exit");
	            System.out.print("Enter your choice: ");
	            choice = scanner.nextInt();

	            switch (choice) {
	                case 1 -> {
	                    System.out.print("Enter ID: ");
	                    int id = scanner.nextInt();
	                    scanner.nextLine(); // Consume newline

	                    System.out.print("Enter Name: ");
	                    String name = scanner.nextLine();

	                    System.out.print("Enter Marks: ");
	                    double marks = scanner.nextDouble();

	                    Student student = new Student(id, name, marks);
	                    service.addStudent(student);
	                }
	                case 2 -> service.viewStudents();
	                case 3 -> {
	                    System.out.print("Enter ID to update: ");
	                    int id = scanner.nextInt();
	                    scanner.nextLine(); // Consume newline

	                    System.out.print("Enter new Name: ");
	                    String newName = scanner.nextLine();

	                    System.out.print("Enter new Marks: ");
	                    double newMarks = scanner.nextDouble();

	                    service.updateStudent(id, newName, newMarks);
	                }
	                case 4 -> {
	                    System.out.print("Enter ID to delete: ");
	                    int id = scanner.nextInt();
	                    service.deleteStudent(id);
	                }
	                case 5 -> System.out.println("Exiting...");
	                default -> System.out.println("Invalid choice!");
	            }
	        } while (choice != 5);

	        scanner.close();
	    }
	}



