import java.util.*;

// Base User class
class User {
    private String login;
    private String password;

    public User(String login, String password) {
        this.login = login;
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public String getPassword() {
        return password;
    }

    public boolean isEqual(User other) {
        return this.login.equals(other.getLogin()) && this.password.equals(other.getPassword());
    }
}

// Singleton Admin class
class Admin {
    private static Admin instance;
    private List<User> accounts = new ArrayList<>();

    private Admin() {}

    public static Admin getInstance() {
        if (instance == null) {
            instance = new Admin();
        }
        return instance;
    }

    public void addUser(User user) {
        accounts.add(user);
        System.out.println("User added: " + user.getLogin());
    }

    public void removeUser(User user) {
        accounts.remove(user);
        System.out.println("User removed: " + user.getLogin());
    }

    public void updateUser(User oldUser, User newUser) {
        int index = accounts.indexOf(oldUser);
        if (index >= 0) {
            accounts.set(index, newUser);
            System.out.println("User updated: " + newUser.getLogin());
        }
    }

    public User findUserByLogin(String login) {
        for (User user : accounts) {
            if (user.getLogin().equals(login)) {
                return user;
            }
        }
        return null;
    }

    public void viewAccounts() {
        System.out.println("Current accounts:");
        for (User user : accounts) {
            System.out.println("- " + user.getLogin());
        }
    }
}

// Teacher class
class Teacher extends User {
    private String assignedCourse;
    private List<String> complaints = new ArrayList<>();

    public Teacher(String login, String password) {
        super(login, password);
    }

    public void viewCourse() {
        System.out.println("Viewing course: " + assignedCourse);
    }

    public void manageCourse(String course) {
        this.assignedCourse = course;
        System.out.println("Managing course: " + course);
    }

    public void putMarks() {
        System.out.println("Putting marks...");
    }
}

// ResearchPaper class
class ResearchPaper {
    private String title;
    private List<String> authors = new ArrayList<>();
    private String journal;
    private Date datePublish;
    private int citation;
    private String doi;

    public ResearchPaper(String title, String journal, String doi) {
        this.title = title;
        this.journal = journal;
        this.doi = doi;
    }

    public String getCitation() {
        return String.valueOf(citation);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ResearchPaper that = (ResearchPaper) obj;
        return Objects.equals(doi, that.doi);
    }

    @Override
    public String toString() {
        return "ResearchPaper{" +
                "title='" + title + '\'' +
                ", journal='" + journal + '\'' +
                ", doi='" + doi + '\'' +
                '}';
    }
}

// News class
class News {
    private String title;
    private String content;
    private boolean isPinned;

    public News(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public void pinNews() {
        isPinned = true;
        System.out.println("News pinned: " + title);
    }
}

// Student class
class Studentt extends User {
    private int year;
    private String major;
    private double gpa;

    public Studentt(String login, String password, int year, String major) {
        super(login, password);
        this.year = year;
        this.major = major;
    }

    public void viewCourses() {
        System.out.println("Viewing courses...");
    }

    public void registerForCourses() {
        System.out.println("Registering for courses...");
    }

    public void viewTranscript() {
        System.out.println("Viewing transcript...");
    }
}

// Manager class
class Manager extends User {
    private String department;

    public Manager(String login, String password, String department) {
        super(login, password);
        this.department = department;
    }

    public void approveStudentRegistration() {
        System.out.println("Approving student registration...");
    }

    public void addCoursesRegistration() {
        System.out.println("Adding courses registration...");
    }

    public void assignCoursesToTeachers() {
        System.out.println("Assigning courses to teachers...");
    }
}

// Researcher interface
interface Researcher {
    int calcHIndex();
    void printPapers();
    void publishResearchPaper();
}

// Comparator interface
interface Comparator<T> {
    int compareTo(T o);
}

// Factory pattern
interface UserFactory {
    User createUser(String login, String password);
}

class ManagerFactory implements UserFactory {
    @Override
    public User createUser(String login, String password) {
        return new Manager(login, password, "Unknown Department");
    }
}

class TeacherFactory implements UserFactory {
    @Override
    public User createUser(String login, String password) {
        return new Teacher(login, password);
    }
}

class StudentFactory implements UserFactory {
    @Override
    public User createUser(String login, String password) {
        return new Studentt(login, password, 1, "Undeclared Major");
    }
}

// Course class
class Course {
    private int courseID;
    private String title;
    private String description;

    public Course(int courseID, String title, String description) {
        this.courseID = courseID;
        this.title = title;
        this.description = description;
    }

    public int getCourseID() {
        return courseID;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }
}

// Main class
public class nNw {
    public static void main(String[] args) {
        Admin admin = Admin.getInstance();
        User user1 = new User("user1", "pass1");
        User user2 = new User("user2", "pass2");

        admin.addUser(user1);
        admin.addUser(user2);

        admin.viewAccounts();

        ManagerFactory managerFactory = new ManagerFactory();
        User manager = managerFactory.createUser("manager1", "pass3");

        TeacherFactory teacherFactory = new TeacherFactory();
        User teacher = teacherFactory.createUser("teacher1", "pass4");

        StudentFactory studentFactory = new StudentFactory();
        User student = studentFactory.createUser("student1", "pass5");

        System.out.println("Manager login: " + manager.getLogin());
        System.out.println("Teacher login: " + teacher.getLogin());
        System.out.println("Student login: " + student.getLogin());
    }
}
