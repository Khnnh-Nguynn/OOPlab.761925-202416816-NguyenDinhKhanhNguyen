import java.util.Scanner;
public class StarTriangle {

	public static void main(String[] args) {

		Scanner Star = new Scanner(System.in);
		
		
		System.out.println("Height?");
		int number = Star.nextInt();	
		
		for (int i = 1; i <= number; i++) {

            for (int j = 1; j <= number - i; j++) {
                System.out.print(" ");
            }
            
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
			
	}

}