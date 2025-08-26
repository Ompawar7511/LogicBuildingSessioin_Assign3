import java.util.Scanner;
class AgeCategory{
	void CheckAgeCategory(int age){
		if (age<18){
			System.out.println("Your age is less");
		}
		else if(age>18||age<70){
			System.out.println("You are audult");
		}
		else{
			System.out.println("Your senior cityzon");
		}
	}
}
public class Problem2{
	public static void main(String args[]){
		Scanner obj=new Scanner(System.in);
		System.out.println("Enter Age");
		int age=obj.nextInt();
		AgeCategory obj2=new AgeCategory();
		obj2.CheckAgeCategory(age);
	}
}