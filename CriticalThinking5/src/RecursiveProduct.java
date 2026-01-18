import java.util.Scanner;

public class RecursiveProduct {

    public static int product(int[] numbers, int index) {
        
        if (index == numbers.length) {
            return 1; 
        }
        
        return numbers[index] * product(numbers, index + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter five numbers:");
        for (int i = 0; i < 5; i++) {
            numbers[i] = scanner.nextInt();
        }
       
        int result = product(numbers, 0);
        
        System.out.printf("The product of the five numbers is: %d\n", result);

        scanner.close();
    }
}