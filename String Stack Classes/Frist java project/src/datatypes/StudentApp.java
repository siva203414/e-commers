package datatypes;
public class Student {

int id;

String name;

int marks;


void eat() {

System.out.println("Student is eating");

}

void sleep() {

System.out.println("Student is sleeping");

}

void study() {

System.out.println("Student is studying");

}

}public class StudentApp {

public static void main(String[] args) {
Student s1 = new Student();

Student s2 = new Student();

s1.eat();

s2.study();

s1.id = 1;

s1.name = "Sahana";

s1.marks = 55;


s2.id = 2;

s2.name = "Omkar";

s2.marks = 99;

System.out.println(s1.id+" "+s1.name+" "+s1.marks);

}
}
