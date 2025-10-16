/* ArrayList with User-Defined Objects(Imp) 
Create a Student class with name and marks. 
Store at least 5 students in an ArrayList. 
Print the list before sorting. 
Sort students by: 
Marks in ascending order. 
Name in alphabetical order. 
Print the list after each sort. */
package collections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Student {
    String name;
    int marks;
    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }
   public String toString() {
        return name + " - " + marks;
    }
}
class Student1{
    public static void main(String[] args) {
        
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("nex", 85));
        students.add(new Student("nora", 70));
        students.add(new Student("java", 90));
        students.add(new Student("python", 60));
        students.add(new Student("Ai", 75));
        System.out.println("Before Sorting");
        for (Student s : students) {
            System.out.println(s);
        }

        
        
              // sorting marks by ascending order
        Collections.sort(students, new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return s1.marks - s2.marks;
            }
        });

        System.out.println("after sorting marks in ascending marks");
        for (Student s : students) {
            System.out.println(s);
        }

          //sort by name
        Collections.sort(students, new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                return s1.name.compareTo(s2.name);
            }
        });
        System.out.println("after sorting name in alphabetical");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
