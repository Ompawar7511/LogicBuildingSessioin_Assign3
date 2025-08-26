import java.util.Scanner;
class Addition{
	void SumOfTwoNumber(int a,int b){
		int c=a+b;
		System.out.println("Addition of "+a+" and "+b+" is "+c);
	}
}
public class Problem1{
public static void main(String args[]){
Scanner sc= new Scanner(System.in);
System.out.println("Enter value of a");
int a=sc.nextInt();
System.out.println("Enter value of b");
int b=sc.nextInt();
Addition obj1=new Addition();
obj1.SumOfTwoNumber(a,b);
}
}