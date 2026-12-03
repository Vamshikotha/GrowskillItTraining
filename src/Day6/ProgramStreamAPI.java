package Day6;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class Student_GSIT{
	public Student_GSIT(String name, int marks) {
		
		this.name = name;
		this.marks = marks;
	}

	String name;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}

	int marks;
}
public class ProgramStreamAPI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Student_GSIT obj1= new Student_GSIT("Astha", 60);
		Student_GSIT obj2= new Student_GSIT("Bhawv", 50);
		Student_GSIT obj3= new Student_GSIT("Chetan", 40);
		Student_GSIT obj4= new Student_GSIT("Dhruv", 70);
		
		List <Student_GSIT> list = new ArrayList<Student_GSIT>();
		list.add(obj1);
		list.add(obj2);
		list.add(obj3);
		list.add(obj4);
		
		//Filter based on names start with A or B
		System.out.println("Filter based on names start with A or B");
		
		List<Student_GSIT> filterList = list.stream().filter(s->s.getName().startsWith("A") || s.getName().startsWith("B")).collect(Collectors.toList());
		
		for(Student_GSIT obj:filterList) {
			System.out.println(obj.name+" "+ obj.marks);
		}
		

	}

}
