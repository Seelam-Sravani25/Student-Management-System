package studentmanagement;
import java.util.*;

	class Student{
	int id;
	String name;
	int age;
	char grade;
	Student(int id,String name,int age,char grade){
	this.id=id;
	this.name=name;
	this.age=age;
	this.grade=grade;
	}
	public int getId(){
	return id;
	}
	public void setName(String name){
	this.name=name;
	}
	public void setAge(int age){
	this.age=age;
	}

	public void setGrade(char grade){
	this.grade=grade;
	}
	public String AllData(){
	return "Id :"+id+"| Name :"+name+"| Grade :"+grade+"|Age :"+age;
	}}
public	class management{
	static final Scanner sc=new Scanner(System.in);
	static ArrayList<Student> StudentList=new ArrayList<>();
	private static void AddStudent(){
	System.out.println("Enter student Id :");
	int id=sc.nextInt();
	sc.nextLine();
	System.out.println("Enter student Name :");
	String name=sc.nextLine();
	System.out.println("Enter student Age :");
	int age=sc.nextInt();
	sc.nextLine();
	System.out.println("Enter student Grade(A/B/C/D) :");
	char grade=sc.next().charAt(0);
	StudentList.add(new Student(id,name,age,grade));
	System.out.println("Student added successfully");
	}
	private static void ViewAllStudent(){
	if(StudentList.isEmpty()){
	System.out.println("List is Empty");
	return;
	}
	for(Student s:StudentList){
	System.out.println(s.AllData());
	}}
	private static void ViewStudent(){
		if(StudentList.isEmpty()){
		System.out.println("List is Empty");
		return;
		}
		System.out.println("enter id of student to be viewed:");
		int Id=sc.nextInt();
		for(Student s:StudentList){
			if(s.getId()==Id) {
		System.out.println(s.AllData());
		}}}
	private static void UpdateStudent(){
	System.out.println("Enter id of student to be updated :");
	int Id=sc.nextInt();
	for(Student s:StudentList){
	if(s.getId()==Id){
	sc.nextLine();
	System.out.println("Enter a new Name:");
	String Name=sc.nextLine();
	s.setName(Name);
	System.out.println("Enter a new grade:");
	s.setGrade(sc.next().charAt(0));
	System.out.println("Enter a new Age:");
	s.setAge(sc.nextInt());
	System.out.println("student details updated successfully...");
	return;
	}}
	System.out.println("student not found ");
	}
	private static void DeleteStudent(){
	System.out.println("Enter id of student to delete:");
	int Id=sc.nextInt();
	Iterator<Student> it=StudentList.iterator();
	while(it.hasNext()){
	if(it.next().getId()==Id){
	it.remove();
	System.out.println("student deleted.");
	return;
	}}
	System.out.println("student not found..");
	}
	public static void main(String[] args){
	System.err.println("-----Student Management System-----");
	System.out.println("1.Add Student");
	System.out.println("2.View Student");
	System.out.println("3.Update Student");
	System.out.println("4.Delete Student");
	System.out.println("5.List All Students");
	System.out.println("6.Exit");
	while(true) {
	System.out.print("Enter your option :");
	int n=sc.nextInt();
	switch(n){
	case 1:
	AddStudent();
	break;
	case 2:
	ViewStudent();
	break;
	case 3:
	UpdateStudent();
	break;
	case 4: 
	DeleteStudent();
	break;
	case 5:
	ViewAllStudent();
	break;
	case 6:
	System.exit(0);
	break;
	default:
	System.out.println("Invalid number");

	}}}}










