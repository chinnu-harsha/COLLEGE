import java.util.ArrayList;
import java.util.List;

public class Annamacharyauniversity {

    // Staff class
    public static class Staff {
        private int staffId;
        private String name;
        private String department;
        private String role;

        public Staff(int staffId, String name, String department, String role) {
            this.staffId = staffId;
            this.name = name;
            this.department = department;
            this.role = role;
        }

        @Override
        public String toString() {
            return "Staff ID: " + staffId + ", Name: " + name + ", Department: " + department + ", Role: " + role;
        }
    }

    // AttendanceRecord class to hold attendance info
    public static class AttendanceRecord {
        private String date;
        private String status;

        public AttendanceRecord(String date, String status) {
            this.date = date;
            this.status = status;
        }

        public String getStatus() {
            return status;
        }
    }

    // Student class
    public static class Student {
        private int studentId;
        private String name;
        private String course;
        private int year;
        private List<AttendanceRecord> attendanceRecord;

        public Student(int studentId, String name, String course, int year) {
            this.studentId = studentId;
            this.name = name;
            this.course = course;
            this.year = year;
            this.attendanceRecord = new ArrayList<>();
        }

        public void markAttendance(String date, String status) {
            attendanceRecord.add(new AttendanceRecord(date, status));
        }

        public String attendanceSummary() {
            int presentDays = 0;
            int totalDays = attendanceRecord.size();
            for (AttendanceRecord record : attendanceRecord) {
                if ("Present".equalsIgnoreCase(record.getStatus())) {
                    presentDays++;
                }
            }
            return name + " attended " + presentDays + " out of " + totalDays + " days.";
        }

        @Override
        public String toString() {
            return "Student ID: " + studentId + ", Name: " + name + ", Course: " + course + ", Year: " + year;
        }
    }

    // University fields
    private List<Staff> staffMembers;
    private List<Student> students;

    // Constructor
    public Annamacharyauniversity() {
        staffMembers = new ArrayList<>();
        students = new ArrayList<>();
    }

    // Add staff member
    public void addStaff(Staff staff) {
        staffMembers.add(staff);
    }

    // Add student
    public void addStudent(Student student) {
        students.add(student);
    }

    // Get staff list as strings
    public List<String> getStaffList() {
        List<String> list = new ArrayList<>();
        for (Staff s : staffMembers) {
            list.add(s.toString());
        }
        return list;
    }

    // Get student list as strings
    public List<String> getStudentList() {
        List<String> list = new ArrayList<>();
        for (Student st : students) {
            list.add(st.toString());
        }
        return list;
    }

    // Get students as objects (for attendance)
    public List<Student> getStudents() {
        return students;
    }

    // Main method to demo usage
    public static void main(String[] args) {
        Annamacharyauniversity university = new Annamacharyauniversity();

        // Add staff members
        Staff staff1 = new Staff(101, "Dr. Rao", "Computer Science", "Professor");
        Staff staff2 = new Staff(102, "Ms. subhadra", "Mathematics", "assintant professor");
        university.addStaff(staff1);
        university.addStaff(staff2);

        // Add students
        Student student1 = new Student(201, "Ajay Kumar", "Computer Science", 4);
        Student student2 = new Student(202, "Deepthi", "Mathematics", 3);
        university.addStudent(student1);
        university.addStudent(student2);

        // Mark attendance
        student1.markAttendance("2025-08-18", "Present");
        student1.markAttendance("2025-08-19", "Absent");
        student2.markAttendance("2025-08-18", "Present");
        student2.markAttendance("2025-08-19", "Present");

        // Print staff members
        System.out.println("Staff Members at Annamacharya University:");
        for (String s : university.getStaffList()) {
            System.out.println(s);
        }

        // Print students and attendance summary
        System.out.println("\nStudents and Attendance Summary:");
        for (Student st : university.getStudents()) {
            System.out.println(st);
            System.out.println(st.attendanceSummary());
            System.out.println("---");
        }
    }
}
