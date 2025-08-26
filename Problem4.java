import java.util.Scanner;
class Simple{
	void AskForPositiveNumber(){
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter number");
	int num=sc.nextInt();
do{
	if(num<=0){
		System.out.println("Enter a Positiive number ="+num);
	}
   num=sc.nextInt();
 
}while(num<=0);
	System.out.println("You enter Positive Number");

}
}
public class Problem4{
	public static void main(String args[]){
	Simple obj=new Simple();
	obj.AskForPositiveNumber();
	}
}