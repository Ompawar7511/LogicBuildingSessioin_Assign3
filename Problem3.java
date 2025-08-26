class Simple{
	void PrintEvenNumbers(){
	int num=1;
	while(num<=50){
		if(num%2==0){
			System.out.print(num+",");
		}	
		num++;
	}

	}
}
public class Problem3{
	public static void main(String args[]){
		Simple obj=new Simple();
		obj.PrintEvenNumbers();
	}
}