import java.util.Scanner;

public class Calculator {

	private static double addition(double a, double b) {
		return a + b;
	}

	private static double subtraction(double a, double b) {
		return a - b;
	}

	private static double multiplication(double a, double b) {
		return a * b;
	}

	private static double division(double a, double b) {

		if(b==0) {
			System.out.println("Second number should not be Zero");
			return 0;
		}
		return a / b;
	}

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);


		Boolean run = true;

		while(run) {

			System.out.println("Select operation:");
			System.out.println("1, Addition");
			System.out.println("2, Subtraction");
			System.out.println("3, multiplication");
			System.out.println("4, division");
			System.out.println("5, Exit");

			int choice = scan.nextInt();

			if(choice==5) {
				run=false;
				System.out.println("Exiting calculator");
				break;
			}

			if(choice>=1 && choice<=5) {
				System.out.println("Enter the first number");
				double num1 = scan.nextDouble();
				System.out.println("Enter the second number");
				double num2 = scan.nextDouble();

				Double result = 0.00;

				switch(choice){
				case 1:
					result = addition(num1,num2);
					break;
				case 2:
					result = subtraction(num1,num2);
					break;
				case 3:
					result = multiplication(num1,num2);
					break;
				case 4:
					result = division(num1,num2);
					break;
				}

				System.out.println("Result : " + result);

			}
			else {
				System.out.println("Invalid Choice");
				return;
			}

		}

	}

}
