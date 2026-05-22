import java.util.Scanner;


class Student {
    String name;
    String surn;
    double gpa;
    int id;
    Student(String name,String surname,int id,double gpa){
        this.name = name;
        this.surn = surname;
        this.id = id;
        this.gpa = gpa;
    }
    Student (){}
    String getStudentData(){
        return name + " " + surn + " " + id + " " + gpa;
    }
}
public class lecture {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Student[] students = new Student[n];
        for (int i = 0; i < n; i++) {
            students[i] = new Student();
            students[i].name = sc.next();
            students[i].surn = sc.next();
            students[i].id = sc.nextInt();
            students[i].gpa = sc.nextDouble();
        }
        Student max = students[0];
        for ( Student student : students ) {
            System.out.println(student.getStudentData());
            if (student.gpa > max.gpa) {
                max = student;
            }
        }
        System.out.println(" ");
        System.out.println(max.getStudentData());
    }
}
