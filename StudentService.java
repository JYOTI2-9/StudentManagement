package StudentManagement;


	import java.util.ArrayList;

	public class StudentService {
	    private ArrayList<Student> studentList = new ArrayList<>();

	    public void addStudent(Student student) {
	        studentList.add(student);
	        System.out.println("Student added successfully.");
	    }

	    public void viewStudents() {
	        if (studentList.isEmpty()) {
	            System.out.println("No students available.");
	        } else {
	            for (Student s : studentList) {
	                System.out.println(s);
	            }
	        }
	    }

	    public void updateStudent(int id, String newName, double newMarks) {
	        Student s = findStudentById(id);
	        if (s != null) {
	            s.setName(newName);
	            s.setMarks(newMarks);
	            System.out.println("Student updated successfully.");
	        } else {
	            System.out.println("Student not found.");
	        }
	    }

	    public void deleteStudent(int id) {
	        Student s = findStudentById(id);
	        if (s != null) {
	            studentList.remove(s);
	            System.out.println("Student deleted successfully.");
	        } else {
	            System.out.println("Student not found.");
	        }
	    }

	    private Student findStudentById(int id) {
	        for (Student s : studentList) {
	            if (s.getId() == id) {
	                return s;
	            }
	        }
	        return null;
	    }
	}



