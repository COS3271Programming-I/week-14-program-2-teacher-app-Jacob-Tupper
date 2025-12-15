package teacher_app;

import java.util.Scanner;
import java.io.PrintStream;

public class Teacher_app {
	static Scanner usin = new Scanner(System.in);
	static PrintStream so = System.out;
	
	public static void main(String[] args) {
		//Created Variables
		String MFirst, MLast, Mgender, Mheight, Methnicity, Mreligion, MFav_food;
		String MMajor, MClass, Memail, MSchool, MHobbie, objClass;
		int Mage, Mweight, selection, stud_sel, population = 0;
		int pop_sel = 0;
		
		so.print("How many people are you creating? "); population = usin.nextInt();
		Person2[] Person = new Person2[population];

			
		for (int i = 0; i<population;i++) {
			//Collecting information about the person and student
			so.print("What role is your Person?\nNot in School(1)\nA Student(2)\nA Teacher(3)\nSelection: ");stud_sel = usin.nextInt(); 
			so.print("Enter Name(First Last): "); MFirst = usin.next(); MLast = usin.next();
			so.print("Age: ");Mage = usin.nextInt();
			so.print("Weight: ");Mweight = usin.nextInt();Mgender = usin.nextLine();
			so.print("Gender: ");Mgender = usin.nextLine();
			so.print("Height: ");Mheight = usin.nextLine();
			so.print("Ethnicity: ");Methnicity = usin.nextLine();
			so.print("Religion: ");Mreligion = usin.nextLine();
			so.print("Favorite Food: ");MFav_food = usin.nextLine();
			
			//(First, Last, age, weight, gender, height, ethnicity, religion, Fav_Food)
			Person[i] = new Person2(MFirst, MLast, Mage, Mweight, Mgender, Mheight, 
					Methnicity, Mreligion, MFav_food);
			
			//Creating a Student
			if(stud_sel == 2) {
				//StudentPop[itter_s] = new Student(Person[i], " ", " ", " ");
				Person[i] = new Student(Person[i]," ", " ", " ");
				so.println("\nAcademic information");
				so.print("Major: ");MMajor = usin.next();
				so.print("Student Email: ");Memail = usin.next();
				so.print("Adademic Year(Freshman - Senior): ");MClass = usin.next();
				//(Major, Class, Email)
				((Student)Person[i]).update(MMajor, MClass, Memail);
			}
			else if(stud_sel == 3) {
				//TeacherPop[itter_t] = new Teacher(Person[i], " ", " ", " ");
				Person[i] = new Teacher(Person[i], " ", " ", " ");
				so.println("\nAcademic information");
				so.print("School: ");MSchool = usin.nextLine();
				so.print("Teacher Email: ");Memail = usin.next();MHobbie = usin.nextLine();
				so.print("Favorite Hobbie: ");MHobbie = usin.nextLine();
				//(Major, Class, Email)
				((Teacher)Person[i]).update(MSchool, MHobbie, Memail);
			}
		}
		
		//int stu_pop = StudentPop.length;
		//int teach_pop = TeacherPop.length;
		
		//Created a Selection Process
		whileLoop:
		while (true) {
			so.println("\nCurrent Person: " + Person[pop_sel].First + " " + Person[pop_sel].Last);
			so.print("\n1. Retrieve Personal Information\n2. Retireve Academic information\n"
					+ "3. Eat Food\n4. Go to Class\n5. Apply to a School or Change Major\n"
					+ "6. Change Person\n7. Print List\n8. Do Hobbie\n"
					+ "9. Quit Program\nSeletion: "); selection = usin.nextInt();
			switch(selection) {
				case(1) : {Person[pop_sel].getinfo();break;} //Retrieving Person information
				case(2) : {
					if(((Student) Person[pop_sel]).Major != " ") {
						((Student) Person[pop_sel]).getinfo();
					}
					else {so.print("\nThat person was not a student\n");}
					break;} //Retrieving Student Info
				case(3) : {Person[pop_sel].eat_food();break;} //Eating food
				case(4) : {if(((Student) Person[pop_sel]).Major != " ") {
					if (Person[pop_sel] instanceof Student) ((Student) Person[pop_sel]).go_to_class();
					else ((Teacher) Person[pop_sel]).go_to_class();
					}
					else {so.print("\nThat person was not a student\n");}
					break;} //Going to class if a student
				case(5): {if(((Student) Person[pop_sel]).Major == " ") {
					so.println("\nAcademic information");
					so.print("Major: ");MMajor = usin.next();
					so.print("Student Email: ");Memail = usin.next();
					so.print("Adademic Year(Freshman - Senior): ");MClass = usin.next();
					//(Major, Class, Email)
					((Student) Person[pop_sel]).update(MMajor, MClass, Memail);
					} //If the user wanted to change to student
					else {so.println("\nEnter New Major");
					so.print("Major: ");MMajor = usin.next();
					((Student) Person[pop_sel]).change_major(MMajor);} //If the user wanted to change majors
					break;}
				case(6) : {
				so.print("Enter Name(First Last): "); MFirst = usin.next(); MLast = usin.next();
				so.print("Age: ");Mage = usin.nextInt();
				so.print("Weight: ");Mweight = usin.nextInt();
				so.print("Gender: ");Mgender = usin.next();
				so.print("Height: ");Mheight = usin.next();
				so.print("Ethnicity: ");Methnicity = usin.next();
				so.print("Religion: ");Mreligion = usin.next();
				so.print("Favorite Food: ");MFav_food = usin.next();
				Person[pop_sel].update(MFirst, MLast, Mage, Mweight, Mgender, Mheight, Methnicity, Mreligion, MFav_food);
				break;} //if user wanted to change the person
				//Printing The population out
				case(7) : {
					for(int i = 0; i<population; i++) {
						if((Person[i] instanceof Student)||(Person[i] instanceof Teacher)) objClass = Person[i].getClass().getSimpleName();
						else objClass = "Human Being";
						so.print("Person " + Math.addExact(i, 1) + " " + Person[i].First + " " + Person[i].Last
								+ ", age " + Person[i].age + ", " + objClass + "; ");
					} 
					so.print("\nSwitch to Person(#): "); pop_sel = usin.nextInt() - 1;
					break;
				}
				case(8) : {if (Person[pop_sel] instanceof Teacher) ((Teacher) Person[pop_sel]).hobbie();
				else so.print(Person[pop_sel].First + " has no hobbies");break;}
				default : {break whileLoop;} //exited loop
				}
			}
		}
}
