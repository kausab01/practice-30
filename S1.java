import java.util.Scanner;

public class S1 {

	public static void main(String[] args) {
	
		Scanner s=new Scanner(System.in);
		System.out.print("String  : ");
		String a=s.nextLine();//Asterisc Computer Institute
		
		System.out.print("index  : ");
		int b=s.nextInt();//Asterisc Computer Institute
		System.out.print("index  : ");
		int c=s.nextInt();
		System.out.println("The character at position "+b+" is "+a.charAt(b));
		System.out.println("The character at position "+c+" is "+a.charAt(c));
		
	}

}
