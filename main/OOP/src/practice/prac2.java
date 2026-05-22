package practice;

import java.util.Scanner;


class Student {
     String name;
     int id;
     int year_of_study;

    public Student(String name, int id){
        this.name = name;
        this.id = id;
        this.year_of_study = 1;
    }



    public String getname(){
        return name;
    }

    public int getid(){
        return id;
    }

    public int getyear_of_study(){
        return year_of_study;
    }

    public void next_yofs(){
        year_of_study++;
    }
}

    public class prac2 {


        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            String name = sc.nextLine();
            int id = sc.nextInt();

            Student student = new Student(name, id);
            System.out.println(student.getname());
            System.out.println(student.getid());
            System.out.println(student.getyear_of_study());

            student.next_yofs();
            System.out.println("increment" + " " + student.getyear_of_study());


        }
    }

